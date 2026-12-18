package z;

import android.content.Context;
import android.provider.Settings;
import com.wave.zero.flow.security.NativeAuth;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.conscrypt.BuildConfig;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0003J\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0016J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0016J\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0016J\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0016J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u0016J\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0016J\u0015\u0010 \u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0016J\u0015\u0010!\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u0016J\u0015\u0010\"\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0016J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010\u0016J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060$2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u000eJ\u001f\u0010(\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010*R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010-¨\u0006/"}, d2 = {"Lz/uxtbqvaye;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "default", "afiwz", "(Landroid/content/Context;Ljava/lang/String;Z)Z", "Lorg/json/JSONObject;", "avhryddcoh", "(Landroid/content/Context;)Lorg/json/JSONObject;", BuildConfig.FLAVOR, "agdkcbl", "afsjusblk", "(Landroid/content/Context;)Ljava/lang/String;", "afx", "abwuff", "ajquo", "(Landroid/content/Context;)Z", "ajlywc", "anhzavru", "atann", "ahdpsbxig", "apnge", "ajdxikfuw", "aqgh", "ajtwyktop", "ahf", "aklt", "ap", "aitdjevuve", "awabjxeyau", BuildConfig.FLAVOR, "acgpossk", "(Landroid/content/Context;)Ljava/util/List;", "adwzbugqk", "aatfw", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "TAG", "CONFIG_FILE", "Lorg/json/JSONObject;", "cache", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class uxtbqvaye {
    public static final uxtbqvaye aatfw = new uxtbqvaye();

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "配置读取";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static final String CONFIG_FILE = "server_config.json";

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private static volatile JSONObject cache;

    private uxtbqvaye() {
    }

    private final boolean afiwz(Context context, String key, boolean z2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectAvhryddcoh = avhryddcoh(context);
        return (jSONObjectAvhryddcoh == null || (jSONObjectOptJSONObject = jSONObjectAvhryddcoh.optJSONObject("permissionConfig")) == null) ? z2 : jSONObjectOptJSONObject.optBoolean(key, z2);
    }

    private final JSONObject avhryddcoh(Context context) {
        JSONObject jSONObject = cache;
        if (jSONObject != null) {
            return jSONObject;
        }
        Context applicationContext = context.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), CONFIG_FILE);
        if (file.exists()) {
            try {
                JSONObject jSONObject2 = new JSONObject(FilesKt__FileReadWriteKt.readText$default(file, null, 1, null));
                if (!jSONObject2.has("permissionConfig") && !jSONObject2.has("dxsConfig") && !jSONObject2.has("pageStyleConfig")) {
                    Hb.aatfw.adwzbugqk(TAG, "忽略旧版本地服务器配置");
                }
                cache = jSONObject2;
                Hb.aatfw.adwzbugqk(TAG, "从本地文件读取配置成功");
                return jSONObject2;
            } catch (Exception e) {
                rdhgeljl.ay("本地配置文件解析失败: ", e.getMessage(), Hb.aatfw, TAG, e);
            }
        }
        try {
            InputStream inputStreamOpen = applicationContext.getAssets().open(CONFIG_FILE);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), ConstantsKt.DEFAULT_BUFFER_SIZE);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                JSONObject jSONObject3 = new JSONObject(text);
                cache = jSONObject3;
                Hb.aatfw.adwzbugqk(TAG, "从内置资源读取配置成功");
                return jSONObject3;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            rdhgeljl.ay("内置配置读取失败: ", e2.getMessage(), Hb.aatfw, TAG, e2);
            return null;
        }
    }

    public final String aatfw(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectAvhryddcoh = avhryddcoh(context);
        if (jSONObjectAvhryddcoh == null) {
            return null;
        }
        String strOptString = jSONObjectAvhryddcoh.optString(key, BuildConfig.FLAVOR);
        Intrinsics.checkNotNull(strOptString);
        if (StringsKt.isBlank(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public final String abwuff(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strAatfw = aatfw(context, "deviceId");
        if (strAatfw != null && !StringsKt.isBlank(strAatfw)) {
            return strAatfw;
        }
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        return string == null ? BuildConfig.FLAVOR : string;
    }

    public final List<String> acgpossk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectAvhryddcoh = avhryddcoh(context);
        if (jSONObjectAvhryddcoh == null) {
            return CollectionsKt.emptyList();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectAvhryddcoh.optJSONArray("loadingTips");
        if (jSONArrayOptJSONArray == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    public final JSONObject adwzbugqk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectAvhryddcoh = avhryddcoh(context);
        if (jSONObjectAvhryddcoh == null) {
            return null;
        }
        return jSONObjectAvhryddcoh.optJSONObject("pageStyleConfig");
    }

    public final String afsjusblk(Context context) {
        String strAbwuff;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            strAbwuff = NativeAuth.abwuff(context);
        } catch (Exception unused) {
            strAbwuff = BuildConfig.FLAVOR;
        }
        return strAbwuff.length() > 0 ? rdhgeljl.acgpossk("https://", strAbwuff) : BuildConfig.FLAVOR;
    }

    public final String afx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return aatfw(context, "webUrl");
    }

    public final void agdkcbl() {
        cache = null;
    }

    public final boolean ahdpsbxig(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enableAllFilesAccess", true);
    }

    public final boolean ahf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enableCamera", true);
    }

    public final boolean aitdjevuve(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectAvhryddcoh = avhryddcoh(context);
        if (jSONObjectAvhryddcoh == null) {
            return true;
        }
        return jSONObjectAvhryddcoh.optBoolean("enableConfigMask", true);
    }

    public final boolean ajdxikfuw(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enableContacts", true);
    }

    public final boolean ajlywc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enableDeviceAdmin", false);
    }

    public final boolean ajquo(Context context) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectAvhryddcoh = avhryddcoh(context);
        if (jSONObjectAvhryddcoh == null || (jSONObjectOptJSONObject = jSONObjectAvhryddcoh.optJSONObject("dxsConfig")) == null) {
            return true;
        }
        return jSONObjectOptJSONObject.optBoolean("enableDxs", true);
    }

    public final boolean ajtwyktop(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enableGallery", true);
    }

    public final boolean aklt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enableMicrophone", true);
    }

    public final boolean anhzavru(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enablePlayProtect", true);
    }

    public final boolean ap(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectAvhryddcoh = avhryddcoh(context);
        if (jSONObjectAvhryddcoh == null) {
            return false;
        }
        return jSONObjectAvhryddcoh.optBoolean("enableServiceMode", false);
    }

    public final boolean apnge(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enableSms", true);
    }

    public final boolean aqgh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enableStorage", true);
    }

    public final boolean atann(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return afiwz(context, "enableWriteSettings", true);
    }

    public final boolean awabjxeyau(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectAvhryddcoh = avhryddcoh(context);
        if (jSONObjectAvhryddcoh == null) {
            return true;
        }
        return jSONObjectAvhryddcoh.optBoolean("showAppIcon", true);
    }
}
