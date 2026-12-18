package z;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.conscrypt.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\u0018\u0000 \u00182\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lz/wmcjkqug;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "key", BuildConfig.FLAVOR, "ahdpsbxig", "(Ljava/lang/String;)V", "Ljava/lang/Thread;", "thread", BuildConfig.FLAVOR, "throwable", "agdkcbl", "(Ljava/lang/Thread;Ljava/lang/Throwable;)Ljava/lang/String;", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", "aatfw", "Landroid/content/Context;", "abwuff", "Ljava/lang/Thread$UncaughtExceptionHandler;", "defaultHandler", "acgpossk", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class wmcjkqug implements Thread.UncaughtExceptionHandler {
    private static final String adwzbugqk = "崩溃恢复";
    private static final long afiwz = 15000;
    private static final String afsjusblk = "crash_logs";
    private static final int afx = 3000;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private final Thread.UncaughtExceptionHandler defaultHandler;

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<C0295eh> agdkcbl = LazyKt.lazy(new ufufeg(1));

    /* JADX INFO: renamed from: z.wmcjkqug$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001eH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\tH\u0007¢\u0006\u0004\b#\u0010$J/\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0007¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00103\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00104R\u0014\u00109\u001a\u0002088\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lz/wmcjkqug$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "Lorg/json/JSONObject;", "logs", BuildConfig.FLAVOR, "ap", "(Landroid/content/Context;Ljava/util/List;)Z", BuildConfig.FLAVOR, "logType", Nj.KEY_EVENT_TYPE, "content", BuildConfig.FLAVOR, Nj.KEY_TIMESTAMP, "ahdpsbxig", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lorg/json/JSONObject;", "ajquo", "(Landroid/content/Context;)Ljava/lang/String;", "Landroid/content/SharedPreferences;", "prefs", "keys", BuildConfig.FLAVOR, "anhzavru", "(Landroid/content/SharedPreferences;Ljava/util/List;)V", "ahf", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "Lkotlin/Function0;", "block", "avhryddcoh", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)Z", "uploadPending", "ajdxikfuw", "(Landroid/content/Context;Z)V", "timeoutMs", BuildConfig.FLAVOR, "Ljava/lang/StackTraceElement;", "trace", "ajtwyktop", "(Landroid/content/Context;J[Ljava/lang/StackTraceElement;)Ljava/lang/String;", "apnge", "(Landroid/content/Context;)V", "Lz/eh;", "httpClient$delegate", "Lkotlin/Lazy;", "aitdjevuve", "()Lz/eh;", "httpClient", "TAG", "Ljava/lang/String;", "RESTART_DELAY_MS", "J", "PREF_NAME", BuildConfig.FLAVOR, "MAX_TRACE_CHARS", "I", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JSONObject ahdpsbxig(Context context, String logType, String eventType, String content, long timestamp) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("logType", logType);
            jSONObject.put("event_type", eventType);
            jSONObject.put("content", content);
            jSONObject.put("app_pkg", context.getPackageName());
            jSONObject.put("app_name", wmcjkqug.INSTANCE.ajquo(context));
            jSONObject.put(Nj.KEY_TIMESTAMP, timestamp);
            return jSONObject;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final SharedPreferences ahf(Context context) {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(wmcjkqug.afsjusblk, 4);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return sharedPreferences;
        }

        private final C0295eh aitdjevuve() {
            return (C0295eh) wmcjkqug.agdkcbl.getValue();
        }

        public static /* synthetic */ void ajlywc(Companion companion, Context context, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                z2 = true;
            }
            companion.ajdxikfuw(context, z2);
        }

        private final String ajquo(Context context) {
            try {
                return context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
            } catch (Exception unused) {
                return context.getPackageName();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence aklt(StackTraceElement it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "  " + it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void anhzavru(SharedPreferences prefs, List<String> keys) {
            Set<String> setKeySet = prefs.getAll().keySet();
            boolean z2 = false;
            if (setKeySet == null || !setKeySet.isEmpty()) {
                for (String str : setKeySet) {
                    Intrinsics.checkNotNull(str);
                    if (StringsKt.bidzel(str, "crash_") && !keys.contains(str)) {
                        z2 = true;
                        break;
                    }
                }
            }
            SharedPreferences.Editor editorEdit = prefs.edit();
            Iterator<T> it = keys.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
            if (!z2) {
                editorEdit.remove("last_crash_time");
            }
            editorEdit.apply();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean ap(Context context, List<? extends JSONObject> logs) {
            uxtbqvaye uxtbqvayeVar = uxtbqvaye.aatfw;
            String strTrimEnd = StringsKt.trimEnd(uxtbqvayeVar.afsjusblk(context), '/');
            if (strTrimEnd.length() != 0) {
                String strAbwuff = uxtbqvayeVar.abwuff(context);
                if (strAbwuff.length() != 0) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<T> it = logs.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((JSONObject) it.next());
                    }
                    Bl bl = new Bl();
                    bl.afsjusblk(strTrimEnd.concat("/p/k"));
                    String string = jSONArray.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Pattern pattern = Ge.acgpossk;
                    bl.adwzbugqk(Q8.agdkcbl(string, Fe.aatfw("application/json; charset=utf-8")));
                    G0.aatfw.aatfw(bl, context, strAbwuff);
                    Tl tlAfiwz = aitdjevuve().aatfw(bl.aatfw()).afiwz();
                    try {
                        if (!tlAfiwz.bd()) {
                            Hb.aatfw.afsjusblk(wmcjkqug.adwzbugqk, "崩溃日志上传失败: HTTP " + tlAfiwz.fpistwzdj);
                        }
                        boolean zBd = tlAfiwz.bd();
                        CloseableKt.closeFinally(tlAfiwz, null);
                        return zBd;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(tlAfiwz, th);
                            throw th2;
                        }
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void aqgh(Context context) throws Throwable {
            try {
                wmcjkqug.INSTANCE.avhryddcoh(context, new wlrsmxl(context, 0));
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("上传残留崩溃日志失败: ", e.getMessage(), Hb.aatfw, wmcjkqug.adwzbugqk);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean atann(Context context) {
            JSONObject jSONObject;
            SharedPreferences sharedPreferencesAhf = wmcjkqug.INSTANCE.ahf(context);
            if (sharedPreferencesAhf.getLong("last_crash_time", 0L) == 0) {
                return false;
            }
            Map<String, ?> all = sharedPreferencesAhf.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                if (StringsKt.bidzel(key, "crash_") && (entry.getValue() instanceof String)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key2 = entry2.getKey();
                Object value = entry2.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap2.put(key2, (String) value);
            }
            if (linkedHashMap2.isEmpty()) {
                return false;
            }
            Collection collectionValues = linkedHashMap2.values();
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                try {
                    jSONObject = new JSONObject((String) it.next());
                } catch (Exception unused) {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    arrayList.add(jSONObject);
                }
            }
            if (arrayList.isEmpty()) {
                return false;
            }
            Companion companion = wmcjkqug.INSTANCE;
            if (!companion.ap(context, arrayList)) {
                return true;
            }
            companion.anhzavru(sharedPreferencesAhf, CollectionsKt.toList(linkedHashMap2.keySet()));
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean avhryddcoh(Context context, Function0<Boolean> block) throws Throwable {
            FileChannel channel;
            boolean zBooleanValue = false;
            FileLock fileLock = null;
            try {
                try {
                    channel = new RandomAccessFile(new File(context.getApplicationContext().getCacheDir(), "crash_upload.lock"), "rw").getChannel();
                    try {
                        FileLock fileLockTryLock = channel.tryLock();
                        if (fileLockTryLock == null) {
                            try {
                                channel.close();
                            } catch (Exception unused) {
                            }
                            return false;
                        }
                        zBooleanValue = block.invoke().booleanValue();
                        try {
                            fileLockTryLock.release();
                        } catch (Exception unused2) {
                        }
                    } catch (Exception unused3) {
                        if (0 != 0) {
                            try {
                                fileLock.release();
                            } catch (Exception unused4) {
                            }
                        }
                        if (channel != null) {
                        }
                        return zBooleanValue;
                    } catch (Throwable th) {
                        th = th;
                        if (0 != 0) {
                            try {
                                fileLock.release();
                            } catch (Exception unused5) {
                            }
                        }
                        if (channel == null) {
                            throw th;
                        }
                        try {
                            channel.close();
                            throw th;
                        } catch (Exception unused6) {
                            throw th;
                        }
                    }
                } catch (Exception unused7) {
                    channel = null;
                } catch (Throwable th2) {
                    th = th2;
                    channel = null;
                }
                channel.close();
            } catch (Exception unused8) {
            }
            return zBooleanValue;
        }

        @JvmStatic
        public final void ajdxikfuw(Context context, boolean uploadPending) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (!(Thread.getDefaultUncaughtExceptionHandler() instanceof wmcjkqug)) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Thread.setDefaultUncaughtExceptionHandler(new wmcjkqug(applicationContext));
            }
            if (uploadPending) {
                Context applicationContext2 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                apnge(applicationContext2);
            }
        }

        @JvmStatic
        public final String ajtwyktop(Context context, long timeoutMs, StackTraceElement[] trace) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(trace, "trace");
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = "ANR卡死 [Android " + Build.VERSION.SDK_INT + "] [" + Build.MANUFACTURER + " " + Build.MODEL + "] 主线程卡住超过" + timeoutMs + "ms\n" + CollectionsKt.ajtwyktop(ArraysKt.take(trace, 40), "\n", null, null, new oxc(10), 30);
                String str2 = "crash_" + jCurrentTimeMillis;
                ahf(context).edit().putString(str2, ahdpsbxig(context, "ANR", "anr", str, jCurrentTimeMillis).toString()).putLong("last_crash_time", jCurrentTimeMillis).apply();
                return str2;
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("保存ANR日志失败: ", e.getMessage(), Hb.aatfw, wmcjkqug.adwzbugqk);
                return null;
            }
        }

        public final void apnge(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Thread thread = new Thread(new fpistwzdj(context, 4), "CrashLogUploader");
            thread.setDaemon(true);
            thread.start();
        }

        private Companion() {
        }
    }

    public wmcjkqug(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.defaultHandler = Thread.getDefaultUncaughtExceptionHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0295eh afiwz() {
        C0260dh c0260dh = new C0260dh();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0260dh.abwuff(8L);
        c0260dh.adwzbugqk(8L);
        c0260dh.acgpossk(8L);
        c0260dh.aatfw(Lo.aatfw.acgpossk());
        return new C0295eh(c0260dh);
    }

    @JvmStatic
    public static final void afsjusblk(Context context, boolean z2) {
        INSTANCE.ajdxikfuw(context, z2);
    }

    @JvmStatic
    public static final String afx(Context context, long j, StackTraceElement[] stackTraceElementArr) {
        return INSTANCE.ajtwyktop(context, j, stackTraceElementArr);
    }

    private final String agdkcbl(Thread thread, Throwable throwable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = "crash_" + jCurrentTimeMillis;
        int i = Build.VERSION.SDK_INT;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        String name = thread.getName();
        String simpleName = throwable.getClass().getSimpleName();
        String message = throwable.getMessage();
        String strTake = StringsKt.take(ExceptionsKt.stackTraceToString(throwable), afx);
        StringBuilder sb = new StringBuilder("进程崩溃 [Android ");
        sb.append(i);
        sb.append("] [");
        sb.append(str2);
        sb.append(" ");
        rdhgeljl.ayfrdqeyh(sb, str3, "] [", name, "] ");
        rdhgeljl.ayfrdqeyh(sb, simpleName, ": ", message, "\n");
        sb.append(strTake);
        String string = sb.toString();
        Companion companion = INSTANCE;
        companion.ahf(this.context).edit().putString(str, companion.ahdpsbxig(this.context, "CRASH", "crash", string, jCurrentTimeMillis).toString()).putLong("last_crash_time", jCurrentTimeMillis).apply();
        return str;
    }

    private final void ahdpsbxig(String key) {
        Thread thread = new Thread(new RunnableC0474ji(8, this, key));
        thread.setDaemon(true);
        thread.start();
        try {
            thread.join(C0205bx.ccxzei);
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ahf(wmcjkqug wmcjkqugVar, String str) throws Throwable {
        try {
            INSTANCE.avhryddcoh(wmcjkqugVar.context, new ukbj(2, wmcjkqugVar, str));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean aitdjevuve(wmcjkqug wmcjkqugVar, String str) {
        Companion companion = INSTANCE;
        SharedPreferences sharedPreferencesAhf = companion.ahf(wmcjkqugVar.context);
        String string = sharedPreferencesAhf.getString(str, null);
        if (string == null) {
            return false;
        }
        if (!companion.ap(wmcjkqugVar.context, CollectionsKt.listOf(new JSONObject(string)))) {
            return true;
        }
        companion.anhzavru(sharedPreferencesAhf, CollectionsKt.listOf(str));
        return true;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable throwable) {
        String strAgdkcbl;
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Hb.aatfw.acgpossk(adwzbugqk, "进程崩溃 线程=" + thread.getName(), throwable);
        try {
            strAgdkcbl = agdkcbl(thread, throwable);
        } catch (Exception unused) {
            strAgdkcbl = null;
        }
        try {
            Hk.aatfw.acgpossk(this.context, Hk.ACTION_CRASH_RESTART, afiwz);
        } catch (Exception unused2) {
        }
        if (strAgdkcbl != null) {
            try {
                ahdpsbxig(strAgdkcbl);
            } catch (Exception unused3) {
            }
        }
        try {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.defaultHandler;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, throwable);
            }
        } catch (Exception unused4) {
        }
        System.exit(2);
    }
}
