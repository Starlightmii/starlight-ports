package kotlinx.coroutines.flow;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SharingCommand {
    public static final SharingCommand b;
    public static final SharingCommand c;
    public static final SharingCommand d;
    public static final /* synthetic */ SharingCommand[] e;

    static {
        SharingCommand sharingCommand = new SharingCommand("START", 0);
        b = sharingCommand;
        SharingCommand sharingCommand2 = new SharingCommand("STOP", 1);
        c = sharingCommand2;
        SharingCommand sharingCommand3 = new SharingCommand("STOP_AND_RESET_REPLAY_CACHE", 2);
        d = sharingCommand3;
        e = new SharingCommand[]{sharingCommand, sharingCommand2, sharingCommand3};
    }

    public static SharingCommand valueOf(String str) {
        return (SharingCommand) Enum.valueOf(SharingCommand.class, str);
    }

    public static SharingCommand[] values() {
        return (SharingCommand[]) e.clone();
    }
}
