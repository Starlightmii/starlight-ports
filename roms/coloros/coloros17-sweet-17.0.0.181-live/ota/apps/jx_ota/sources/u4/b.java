package u4;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static Boolean c = null;
    public static String d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f13258e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f13259f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f13260g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static f f13264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static g f13265l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13266a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ThreadLocal f13261h = new ThreadLocal();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a8.b f13262i = new a8.b(17);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i6.e f13263j = new i6.e(29);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k9.a f13257b = new k9.a(29);

    public b(Context context) {
        this.f13266a = context;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023b A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0244 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:106:0x024f A[Catch: all -> 0x024d, TRY_ENTER, TryCatch #6 {, blocks: (B:35:0x00de, B:37:0x00e4, B:38:0x00e6, B:106:0x024f, B:107:0x0257), top: B:162:0x00de }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:138:0x02db  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ed A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:5:0x003a, B:9:0x009b, B:16:0x00a7, B:19:0x00ad, B:32:0x00d9, B:110:0x025a, B:111:0x0262, B:114:0x0265, B:115:0x0266, B:116:0x026e, B:117:0x026f, B:119:0x0297, B:121:0x02a0, B:123:0x02a5, B:129:0x02b0, B:131:0x02b6, B:122:0x02a3, B:141:0x02e4, B:142:0x02ec, B:143:0x02ed, B:144:0x030e, B:145:0x030f, B:146:0x0352), top: B:158:0x003a, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00ad A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:5:0x003a, B:9:0x009b, B:16:0x00a7, B:19:0x00ad, B:32:0x00d9, B:110:0x025a, B:111:0x0262, B:114:0x0265, B:115:0x0266, B:116:0x026e, B:117:0x026f, B:119:0x0297, B:121:0x02a0, B:123:0x02a5, B:129:0x02b0, B:131:0x02b6, B:122:0x02a3, B:141:0x02e4, B:142:0x02ec, B:143:0x02ed, B:144:0x030e, B:145:0x030f, B:146:0x0352), top: B:158:0x003a, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e4 A[Catch: all -> 0x024d, TryCatch #6 {, blocks: (B:35:0x00de, B:37:0x00e4, B:38:0x00e6, B:106:0x024f, B:107:0x0257), top: B:162:0x00de }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TRY_ENTER, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f0 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0118 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TRY_ENTER, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0195 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01a1 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01c7 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01da A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01e2 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01f5 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x0202 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0213 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0229 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0232 A[Catch: all -> 0x0153, DynamiteModule$LoadingException -> 0x0156, RemoteException -> 0x0159, TryCatch #7 {RemoteException -> 0x0159, DynamiteModule$LoadingException -> 0x0156, all -> 0x0153, blocks: (B:34:0x00dd, B:40:0x00e9, B:42:0x00f0, B:43:0x0112, B:47:0x0118, B:49:0x0120, B:51:0x0124, B:52:0x0132, B:59:0x013d, B:67:0x0171, B:69:0x0179, B:70:0x0180, B:71:0x0188, B:66:0x015c, B:74:0x018b, B:75:0x018c, B:76:0x0194, B:77:0x0195, B:78:0x019d, B:81:0x01a0, B:82:0x01a1, B:84:0x01c7, B:86:0x01da, B:88:0x01e2, B:95:0x0223, B:97:0x0229, B:98:0x0232, B:99:0x023a, B:89:0x01f5, B:90:0x01fd, B:93:0x0202, B:94:0x0213, B:100:0x023b, B:101:0x0243, B:102:0x0244, B:103:0x024c, B:109:0x0259), top: B:165:0x00dd }] */
    public static b a(Context context, k9.a aVar) throws DynamiteModule$LoadingException {
        int i9;
        b bVar;
        Cursor cursor;
        int i10;
        Boolean bool;
        f fVarE;
        int i11;
        IObjectWrapper iObjectWrapperE;
        Object objA;
        e eVar;
        g gVar;
        e eVar2;
        boolean z10;
        IObjectWrapper iObjectWrapperE2;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new DynamiteModule$LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = f13261h;
        e eVar3 = (e) threadLocal.get();
        e eVar4 = new e();
        threadLocal.set(eVar4);
        a8.b bVar2 = f13262i;
        Long l4 = (Long) bVar2.get();
        long jLongValue = l4.longValue();
        try {
            bVar2.set(Long.valueOf(SystemClock.uptimeMillis()));
            a aVarQ = aVar.q(context, f13263j);
            int i12 = aVarQ.f13255a;
            int i13 = aVarQ.f13256b;
            StringBuilder sb2 = new StringBuilder(41 + 26 + String.valueOf(i12).length() + 19 + 41 + 1 + String.valueOf(i13).length());
            sb2.append("Considering local module com.google.android.gms.googlecertificates:");
            sb2.append(i12);
            sb2.append(" and remote module com.google.android.gms.googlecertificates:");
            sb2.append(i13);
            Log.i("DynamiteModule", sb2.toString());
            int i14 = aVarQ.c;
            if (i14 != 0) {
                if (i14 != -1) {
                    if (i14 == 1 || aVarQ.f13256b != 0) {
                        if (i14 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat("com.google.android.gms.googlecertificates"));
                            b bVar3 = new b(applicationContext);
                            if (jLongValue == 0) {
                                bVar2.remove();
                            } else {
                                bVar2.set(l4);
                            }
                            cursor2 = eVar4.f13273a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(eVar3);
                            return bVar3;
                        }
                        if (i14 == 1) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i14).length() + 36);
                            sb3.append("VersionPolicy returned invalid code:");
                            sb3.append(i14);
                            throw new DynamiteModule$LoadingException(sb3.toString(), null);
                        }
                        try {
                            i10 = aVarQ.f13256b;
                            try {
                                synchronized (b.class) {
                                    if (b(context)) {
                                        throw new DynamiteModule$LoadingException("Remote loading disabled", null);
                                    }
                                    bool = c;
                                }
                                if (bool != null) {
                                    throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    StringBuilder sb4 = new StringBuilder(41 + 40 + String.valueOf(i10).length());
                                    sb4.append("Selected remote version of com.google.android.gms.googlecertificates, version >= ");
                                    sb4.append(i10);
                                    Log.i("DynamiteModule", sb4.toString());
                                    synchronized (b.class) {
                                        gVar = f13265l;
                                    }
                                    if (gVar != null) {
                                        throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.", null);
                                    }
                                    eVar2 = (e) threadLocal.get();
                                    if (eVar2 != null || eVar2.f13273a == null) {
                                        throw new DynamiteModule$LoadingException("No result cursor", null);
                                    }
                                    Context applicationContext2 = context.getApplicationContext();
                                    Cursor cursor3 = eVar2.f13273a;
                                    new com.google.android.gms.dynamic.a(null);
                                    synchronized (b.class) {
                                        z10 = f13259f >= 2;
                                    }
                                    if (z10) {
                                        Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                        iObjectWrapperE2 = gVar.f(new com.google.android.gms.dynamic.a(applicationContext2), i10, new com.google.android.gms.dynamic.a(cursor3));
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                        iObjectWrapperE2 = gVar.e(new com.google.android.gms.dynamic.a(applicationContext2), i10, new com.google.android.gms.dynamic.a(cursor3));
                                    }
                                    Context context2 = (Context) com.google.android.gms.dynamic.a.a(iObjectWrapperE2);
                                    if (context2 == null) {
                                        throw new DynamiteModule$LoadingException("Failed to get module context", null);
                                    }
                                    bVar = new b(context2);
                                } else {
                                    StringBuilder sb5 = new StringBuilder(41 + 40 + String.valueOf(i10).length());
                                    sb5.append("Selected remote version of com.google.android.gms.googlecertificates, version >= ");
                                    sb5.append(i10);
                                    Log.i("DynamiteModule", sb5.toString());
                                    fVarE = e(context);
                                    if (fVarE != null) {
                                        throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.", null);
                                    }
                                    Parcel parcelA = fVarE.a(6, fVarE.b());
                                    i11 = parcelA.readInt();
                                    parcelA.recycle();
                                    if (i11 >= 3) {
                                        eVar = (e) threadLocal.get();
                                        if (eVar != null) {
                                            throw new DynamiteModule$LoadingException("No cached result cursor holder", null);
                                        }
                                        iObjectWrapperE = fVarE.h(new com.google.android.gms.dynamic.a(context), i10, new com.google.android.gms.dynamic.a(eVar.f13273a));
                                    } else if (i11 == 2) {
                                        Log.w("DynamiteModule", "IDynamite loader version = 2");
                                        iObjectWrapperE = fVarE.f(new com.google.android.gms.dynamic.a(context), i10);
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                        iObjectWrapperE = fVarE.e(new com.google.android.gms.dynamic.a(context), i10);
                                    }
                                    objA = com.google.android.gms.dynamic.a.a(iObjectWrapperE);
                                    if (objA != null) {
                                        throw new DynamiteModule$LoadingException("Failed to load remote module.", null);
                                    }
                                    bVar = new b((Context) objA);
                                }
                                if (jLongValue == 0) {
                                    f13262i.remove();
                                } else {
                                    f13262i.set(l4);
                                }
                                cursor = eVar4.f13273a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                f13261h.set(eVar3);
                                return bVar;
                            } catch (RemoteException e3) {
                                throw new DynamiteModule$LoadingException("Failed to load remote module.", e3, null);
                            } catch (DynamiteModule$LoadingException e10) {
                                throw e10;
                            } catch (Throwable th) {
                                throw new DynamiteModule$LoadingException("Failed to load remote module.", th, null);
                            }
                        } catch (DynamiteModule$LoadingException e11) {
                            String message = e11.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message);
                            Log.w("DynamiteModule", sb6.toString());
                            int i15 = aVarQ.f13255a;
                            if (i15 != 0) {
                                a aVar2 = new a();
                                aVar2.f13255a = i15;
                                if (i15 != 0) {
                                    aVar2.f13256b = 0;
                                } else {
                                    aVar2.f13256b = 0;
                                }
                                int i16 = aVar2.f13255a;
                                if (i16 == 0) {
                                    i9 = 0;
                                } else {
                                    i9 = i16 >= 0 ? -1 : 1;
                                }
                                aVar2.c = i9;
                                if (aVar2.c == -1) {
                                    Log.i("DynamiteModule", "Selected local version of ".concat("com.google.android.gms.googlecertificates"));
                                    bVar = new b(applicationContext);
                                }
                            }
                            throw new DynamiteModule$LoadingException("Remote load failed. No local fallback found.", e11, null);
                        }
                    }
                } else if (aVarQ.f13255a != 0) {
                    i14 = -1;
                    if (i14 == 1) {
                    }
                    if (i14 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat("com.google.android.gms.googlecertificates"));
                        b bVar4 = new b(applicationContext);
                        if (jLongValue == 0) {
                            bVar2.remove();
                        } else {
                            bVar2.set(l4);
                        }
                        cursor2 = eVar4.f13273a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(eVar3);
                        return bVar4;
                    }
                    if (i14 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i14).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i14);
                        throw new DynamiteModule$LoadingException(sb7.toString(), null);
                    }
                    i10 = aVarQ.f13256b;
                    synchronized (b.class) {
                        if (b(context)) {
                            throw new DynamiteModule$LoadingException("Remote loading disabled", null);
                        }
                        bool = c;
                        if (bool != null) {
                            throw new DynamiteModule$LoadingException("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(41 + 40 + String.valueOf(i10).length());
                            sb8.append("Selected remote version of com.google.android.gms.googlecertificates, version >= ");
                            sb8.append(i10);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (b.class) {
                                gVar = f13265l;
                                if (gVar != null) {
                                    throw new DynamiteModule$LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                eVar2 = (e) threadLocal.get();
                                if (eVar2 != null) {
                                }
                                throw new DynamiteModule$LoadingException("No result cursor", null);
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(41 + 40 + String.valueOf(i10).length());
                        sb9.append("Selected remote version of com.google.android.gms.googlecertificates, version >= ");
                        sb9.append(i10);
                        Log.i("DynamiteModule", sb9.toString());
                        fVarE = e(context);
                        if (fVarE != null) {
                            throw new DynamiteModule$LoadingException("Failed to create IDynamiteLoader.", null);
                        }
                        Parcel parcelA2 = fVarE.a(6, fVarE.b());
                        i11 = parcelA2.readInt();
                        parcelA2.recycle();
                        if (i11 >= 3) {
                            eVar = (e) threadLocal.get();
                            if (eVar != null) {
                                throw new DynamiteModule$LoadingException("No cached result cursor holder", null);
                            }
                            iObjectWrapperE = fVarE.h(new com.google.android.gms.dynamic.a(context), i10, new com.google.android.gms.dynamic.a(eVar.f13273a));
                        } else if (i11 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            iObjectWrapperE = fVarE.f(new com.google.android.gms.dynamic.a(context), i10);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            iObjectWrapperE = fVarE.e(new com.google.android.gms.dynamic.a(context), i10);
                        }
                        objA = com.google.android.gms.dynamic.a.a(iObjectWrapperE);
                        if (objA != null) {
                            throw new DynamiteModule$LoadingException("Failed to load remote module.", null);
                        }
                        bVar = new b((Context) objA);
                        if (jLongValue == 0) {
                            f13262i.remove();
                        } else {
                            f13262i.set(l4);
                        }
                        cursor = eVar4.f13273a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f13261h.set(eVar3);
                        return bVar;
                    }
                }
            }
            int i17 = aVarQ.f13255a;
            int i18 = aVarQ.f13256b;
            StringBuilder sb10 = new StringBuilder(41 + 46 + String.valueOf(i17).length() + 23 + String.valueOf(i18).length() + 1);
            sb10.append("No acceptable module com.google.android.gms.googlecertificates found. Local version is ");
            sb10.append(i17);
            sb10.append(" and remote version is ");
            sb10.append(i18);
            sb10.append(".");
            throw new DynamiteModule$LoadingException(sb10.toString(), null);
        } catch (Throwable th2) {
            if (jLongValue == 0) {
                f13262i.remove();
            } else {
                f13262i.set(l4);
            }
            Cursor cursor4 = eVar4.f13273a;
            if (cursor4 != null) {
                cursor4.close();
            }
            f13261h.set(eVar3);
            throw th2;
        }
    }

    public static boolean b(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f13260g)) {
            return true;
        }
        boolean z10 = false;
        if (f13260g == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 268435456);
            if (f4.b.f8799b.c(10000000, context) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z10 = true;
            }
            f13260g = Boolean.valueOf(z10);
            if (z10 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f13258e = true;
            }
        }
        if (!z10) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0171 A[Catch: all -> 0x0154, TryCatch #4 {all -> 0x0154, blocks: (B:60:0x00f0, B:62:0x00f6, B:65:0x00fe, B:80:0x012c, B:82:0x0136, B:84:0x013a, B:93:0x0146, B:97:0x014c, B:98:0x0153, B:104:0x015d, B:105:0x016b, B:107:0x016d, B:109:0x0171, B:110:0x0193, B:111:0x0194), top: B:121:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0194 A[Catch: all -> 0x0154, TRY_LEAVE, TryCatch #4 {all -> 0x0154, blocks: (B:60:0x00f0, B:62:0x00f6, B:65:0x00fe, B:80:0x012c, B:82:0x0136, B:84:0x013a, B:93:0x0146, B:97:0x014c, B:98:0x0153, B:104:0x015d, B:105:0x016b, B:107:0x016d, B:109:0x0171, B:110:0x0193, B:111:0x0194), top: B:121:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0197  */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0155: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:100:0x0155 */
    public static int c(Context context, boolean z10, boolean z11) throws Throwable {
        Cursor cursor;
        MatrixCursor matrixCursor;
        boolean z12;
        Cursor cursor2 = null;
        try {
            try {
                boolean z13 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z10 ? "api" : "api_force_staging").appendPath("com.google.android.gms.googlecertificates").appendQueryParameter("requestStartUptime", String.valueOf(((Long) f13262i.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z14 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i9 = 0; i9 < count; i9++) {
                                    if (!cursorQuery.moveToPosition(i9)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i10 = 0; i10 < columnCount; i10++) {
                                        int type = cursorQuery.getType(i10);
                                        if (type == 0) {
                                            objArr[i10] = null;
                                        } else if (type == 1) {
                                            objArr[i10] = Long.valueOf(cursorQuery.getLong(i10));
                                        } else if (type == 2) {
                                            objArr[i10] = Double.valueOf(cursorQuery.getDouble(i10));
                                        } else if (type == 3) {
                                            objArr[i10] = cursorQuery.getString(i10);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i10] = cursorQuery.getBlob(i10);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th3) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th3;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i11 = matrixCursor.getInt(0);
                            if (i11 > 0) {
                                synchronized (b.class) {
                                    try {
                                        d = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f13259f = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z12 = matrixCursor.getInt(columnIndex2) != 0;
                                            f13258e = z12;
                                        } else {
                                            z12 = false;
                                        }
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                e eVar = (e) f13261h.get();
                                if (eVar == null || eVar.f13273a != null) {
                                    z13 = false;
                                } else {
                                    eVar.f13273a = matrixCursor;
                                }
                                if (z13) {
                                    matrixCursor = null;
                                }
                                z14 = z12;
                            }
                            if (z11 && z14) {
                                throw new DynamiteModule$LoadingException("forcing fallback to container DynamiteLoader impl", null);
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i11;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        if (!(e instanceof DynamiteModule$LoadingException)) {
                            throw e;
                        }
                        String message = e.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 25);
                        sb2.append("V2 version check failed: ");
                        sb2.append(message);
                        throw new DynamiteModule$LoadingException(sb2.toString(), e, null);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new DynamiteModule$LoadingException("Failed to connect to dynamite module ContentResolver.", null);
            } catch (Throwable th5) {
                th = th5;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            if (!(e instanceof DynamiteModule$LoadingException)) {
                throw e;
            }
            String message2 = e.getMessage();
            StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 25);
            sb3.append("V2 version check failed: ");
            sb3.append(message2);
            throw new DynamiteModule$LoadingException(sb3.toString(), e, null);
        } catch (Throwable th6) {
            th = th6;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public static void d(ClassLoader classLoader) throws DynamiteModule$LoadingException {
        g gVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                gVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                gVar = iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
            }
            f13265l = gVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e3) {
            throw new DynamiteModule$LoadingException("Failed to instantiate dynamite loader", e3, null);
        }
    }

    public static f e(Context context) {
        f fVar;
        synchronized (b.class) {
            f fVar2 = f13264k;
            if (fVar2 != null) {
                return fVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    fVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    fVar = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new f(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                }
                if (fVar != null) {
                    f13264k = fVar;
                    return fVar;
                }
            } catch (Exception e3) {
                String message = e3.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 45);
                sb2.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb2.append(message);
                Log.e("DynamiteModule", sb2.toString());
            }
            return null;
        }
    }
}
