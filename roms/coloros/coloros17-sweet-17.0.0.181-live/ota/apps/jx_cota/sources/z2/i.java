package z2;

import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static void a(Exception exc, StringBuilder sb, String str) {
        sb.append(exc.getMessage());
        g0.b(str, sb.toString());
    }

    public static /* synthetic */ String b(int i7) {
        switch (i7) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String c(int i7) {
        switch (i7) {
            case 1:
                return "NONE";
            case 2:
                return "PKG_SIZE_ERROR";
            case 3:
                return "NOT_ENOUGH_STORAGE";
            case 4:
                return "CREATE_NEW_FILE_ERROR";
            case 5:
                return "NO_NETWORK";
            case 6:
                return "NETWORK_ERROR_WAIT_WIFI";
            case 7:
                return "NETWORK_ERROR_CELLULAR_WAIT_WIFI";
            case 8:
                return "NETWORK_ERROR";
            case 9:
                return "UNZIP_ERROR";
            case 10:
                return "CREATE_OR_RENAME_ERROR";
            case 11:
                return "MD5_MATCH_ERROR";
            case 12:
                return "PATCH_FAIL_ERROR";
            case 13:
                return "ERROR";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String d(int i7) {
        switch (i7) {
            case 1:
                return "NONE";
            case 2:
                return "WAIT_START";
            case 3:
                return "START";
            case 4:
                return "PAUSE";
            case 5:
                return "DOWNLOADING";
            case 6:
                return "ABORT";
            case 7:
                return "FINISH";
            case 8:
                return "ERROR";
            case 9:
                return "INSTALLING";
            case 10:
                return "INSTALL_FINISH";
            default:
                return "null";
        }
    }
}
