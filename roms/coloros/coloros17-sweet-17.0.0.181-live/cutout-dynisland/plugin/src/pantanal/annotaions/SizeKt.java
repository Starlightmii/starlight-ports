package pantanal.annotaions;

/* JADX INFO: loaded from: classes.dex */
public final class SizeKt {
    public static final String toSizeString(int i) {
        switch (i) {
            case 1:
                return "2x2";
            case 2:
                return "2x4";
            case 3:
                return "4x4";
            case 4:
                return "Nx2";
            case 5:
                return "1x2";
            case 6:
                return "widget1x1";
            case 7:
                return "sm";
            case 8:
                return "md";
            case 9:
                return "lg";
            case 10:
                return "1x1";
            default:
                return "Unknown";
        }
    }
}
