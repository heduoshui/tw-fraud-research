package z;

import android.content.Context;
import android.content.pm.PackageManager;
import com.nmmedit.protect.NativeUtil;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.conscrypt.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: renamed from: z.la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0007J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0013J\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0013J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001bJ\r\u0010\u001f\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010\u001bJ!\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010'J\u001f\u0010)\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010'J\u001f\u0010*\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010'J\u001f\u0010+\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010'J\u001f\u0010,\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010'J\u0017\u0010-\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b-\u0010.J-\u00101\u001a\u0004\u0018\u00010\u00042\u0006\u0010$\u001a\u00020#2\u0012\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040/\"\u00020\u0004H\u0002¢\u0006\u0004\b1\u00102J/\u00105\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u00106J/\u00107\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u00106J/\u00108\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u00106J\u001f\u0010:\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010;J)\u0010>\u001a\u0004\u0018\u00010\u00042\u0006\u0010$\u001a\u00020#2\u0006\u00103\u001a\u00020\u00042\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\nH\u0002¢\u0006\u0004\b@\u0010\u0003J\u000f\u0010A\u001a\u00020\nH\u0002¢\u0006\u0004\bA\u0010\u0003J\u000f\u0010B\u001a\u00020\nH\u0002¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010\u0003J\u000f\u0010D\u001a\u00020\u0004H\u0002¢\u0006\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010GR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010QR\u0018\u0010W\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010QR\u0018\u0010X\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010QR\u0016\u0010Z\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010YR \u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\\R\u0016\u0010_\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010Y¨\u0006`"}, d2 = {"Lz/la;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "s", "ccffgn", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "aqgh", "(Landroid/content/Context;)V", "ay", "bypu", "key", "anhzavru", BuildConfig.FLAVOR, "aklt", "(Ljava/lang/String;)Ljava/util/List;", "aitdjevuve", "apnge", "ap", "()Ljava/util/List;", "ahf", BuildConfig.FLAVOR, "bfg", "()Z", "bej", "bidzel", "bd", "bfbyn", "fileName", "ccde", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/pm/PackageManager;", "pm", "settingsPkg", "avhryddcoh", "(Landroid/content/pm/PackageManager;Ljava/lang/String;)V", "bbsaicu", "bcllp", "atann", "ayfrdqeyh", "ayvgesiiaw", "awabjxeyau", "(Landroid/content/pm/PackageManager;)V", BuildConfig.FLAVOR, "candidates", "ahdpsbxig", "(Landroid/content/pm/PackageManager;[Ljava/lang/String;)Ljava/lang/String;", "pkg", "resName", "ccuvjvbsoz", "(Landroid/content/pm/PackageManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ces", "ccudb", "value", "agdkcbl", "(Ljava/lang/String;Ljava/lang/String;)V", BuildConfig.FLAVOR, "resId", "ccxzei", "(Landroid/content/pm/PackageManager;Ljava/lang/String;I)Ljava/lang/String;", "btzcnjle", "bolzggiu", "bjbfx", "bqyxran", "ajtwyktop", "()Ljava/lang/String;", "abwuff", "Ljava/lang/String;", "TAG", "acgpossk", "CONFIG_FILE", "Lkotlin/text/Regex;", "adwzbugqk", "Lkotlin/text/Regex;", "BIDI_CONTROL_CHARS", "Lorg/json/JSONObject;", "afiwz", "Lorg/json/JSONObject;", "config", "afsjusblk", "languageConfig", "afx", "brandConfig", "brandLangOverride", "allMatchConfig", "Z", "initDone", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "runtimeCache", "ajdxikfuw", "runtimeCacheInitialized", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C0538la {
    public static final C0538la aatfw;

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "LabelLookup";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static final String CONFIG_FILE = "locateValues.json";

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private static final Regex BIDI_CONTROL_CHARS;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private static volatile JSONObject config;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private static volatile JSONObject languageConfig;

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private static volatile JSONObject brandConfig;

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private static volatile JSONObject brandLangOverride;

    /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
    private static volatile JSONObject allMatchConfig;

    /* JADX INFO: renamed from: ahf, reason: from kotlin metadata */
    private static volatile boolean initDone;

    /* JADX INFO: renamed from: aitdjevuve, reason: from kotlin metadata */
    private static final ConcurrentHashMap<String, String> runtimeCache;

    /* JADX INFO: renamed from: ajdxikfuw, reason: from kotlin metadata */
    private static volatile boolean runtimeCacheInitialized;

    static {
        NativeUtil.classesInit0(14);
        aatfw = new C0538la();
        StringBuilder sb = new StringBuilder("[");
        int[] iArr = {8203, 8206, 8207, 8234, 8235, 8236, 8237, 8238, 8294, 8295, 8296, 8297, 1564, 65279};
        for (int i = 0; i < 14; i++) {
            sb.append((char) iArr[i]);
        }
        sb.append("]+");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        BIDI_CONTROL_CHARS = new Regex(string);
        runtimeCache = new ConcurrentHashMap<>();
    }

    private C0538la() {
    }

    private final native void agdkcbl(String key, String value);

    private final native String ahdpsbxig(PackageManager pm, String... candidates);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native String ajdxikfuw(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native String ajlywc(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native String ajquo(String str);

    private final native String ajtwyktop();

    private final native void atann(PackageManager pm, String settingsPkg);

    private final native void avhryddcoh(PackageManager pm, String settingsPkg);

    private final native void awabjxeyau(PackageManager pm);

    private final native void ayfrdqeyh(PackageManager pm, String settingsPkg);

    private final native void ayvgesiiaw(PackageManager pm, String settingsPkg);

    private final native void bbsaicu(PackageManager pm, String settingsPkg);

    private final native void bcllp(PackageManager pm, String settingsPkg);

    private final native void bjbfx();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native String bjszptugg(String str);

    private final native void bolzggiu();

    private final native void bqyxran();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native String bsocljmojg(String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native String bsu(String str);

    private final native void btzcnjle();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native String bvkuyawo(String str);

    private final native String ccde(Context context, String fileName);

    private final native void ccudb(PackageManager pm, String key, String pkg, String resName);

    private final native void ccuvjvbsoz(PackageManager pm, String key, String pkg, String resName);

    private final native String ccxzei(PackageManager pm, String pkg, int resId);

    private final native void ces(PackageManager pm, String key, String pkg, String resName);

    public final native List<String> ahf();

    public final native List<String> aitdjevuve(String key);

    public final native List<String> aklt(String key);

    public final native String anhzavru(String key);

    public final native List<String> ap();

    public final native List<String> apnge(String key);

    public final native void aqgh(Context context);

    public final native void ay(Context context);

    public final native boolean bd();

    public final native boolean bej();

    public final native boolean bfbyn();

    public final native boolean bfg();

    public final native boolean bidzel();

    public final native void bypu();

    public final native String ccffgn(String s);
}
