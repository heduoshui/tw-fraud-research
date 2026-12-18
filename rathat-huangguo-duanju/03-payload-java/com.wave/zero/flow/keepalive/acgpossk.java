package com.wave.zero.flow.keepalive;

import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.WorkManager;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.AbstractC0475jj;
import z.C0912vp;
import z.Hb;
import z.Nj;
import z.Si;
import z.dgfqxwcseg;
import z.fubqnfu;
import z.oxc;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0014\u0010%\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/wave/zero/flow/keepalive/acgpossk;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/wave/zero/flow/keepalive/acgpossk$aatfw;", "s", BuildConfig.FLAVOR, "afsjusblk", "(Landroid/content/Context;Lcom/wave/zero/flow/keepalive/acgpossk$aatfw;)Z", BuildConfig.FLAVOR, "afiwz", "(Landroid/content/Context;)V", "afx", "abwuff", BuildConfig.FLAVOR, "acgpossk", "()Ljava/lang/String;", "Ljava/lang/String;", "TAG", "WORK_TAG", BuildConfig.FLAVOR, "adwzbugqk", "I", "JOB_ID", BuildConfig.FLAVOR, "J", "INTERVAL_MINUTES", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", BuildConfig.FLAVOR, "Ljava/util/Set;", "enabledStrategies", "agdkcbl", "Ljava/lang/Object;", Nj.ACT_LOCK, "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class acgpossk {

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String TAG = "KeepAliveManager";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static final String WORK_TAG = "keepalive_recovery";

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private static final int JOB_ID = 10001;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private static final long INTERVAL_MINUTES = 15;
    public static final acgpossk aatfw = new acgpossk();

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private static final AtomicBoolean initialized = new AtomicBoolean(false);

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private static final Set<aatfw> enabledStrategies = new LinkedHashSet();

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private static final Object lock = new Object();

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"Lcom/wave/zero/flow/keepalive/acgpossk$aatfw;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "minSdk", "maxSdk", "effectiveness", "<init>", "(Ljava/lang/String;IIII)V", "ffxhxfettt", "I", "afiwz", "()I", "fgxivodr", "adwzbugqk", "fpekqu", "abwuff", "fpistwzdj", "frw", "ftrwp", "fubqnfu", "futhmnkn", "fxjvw", "fxwdeqg", "gb", "gbvwwj", "gcgoe", "gel", "gfwbnhvti", "ggoctv", "gi", "gis", "gjucylgshv", "gjxekhs", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum aatfw {
        DEVICE_ADMIN(24, Integer.MAX_VALUE, 5),
        CONTENT_PROVIDER(24, Integer.MAX_VALUE, 5),
        MEDIA_ROUTE(29, 36, 5),
        MEDIA_BROWSER(24, 35, 4),
        DUAL_PROCESS_AIDL(29, 34, 4),
        FCM_WAKE(24, Integer.MAX_VALUE, 4),
        WORK_MANAGER(24, Integer.MAX_VALUE, 4),
        JOB_SCHEDULER(24, Integer.MAX_VALUE, 3),
        ALARM_EXACT_CHAIN(23, Integer.MAX_VALUE, 3),
        MEDIA_STORE_OBSERVE(29, 35, 4),
        WAKE_LOCK(29, Integer.MAX_VALUE, 4),
        SILENT_AUDIO(29, 34, 3),
        OOM_PROTECT(24, Integer.MAX_VALUE, 5),
        NOTIFICATION_LISTEN(24, Integer.MAX_VALUE, 3),
        TILE_SERVICE(24, Integer.MAX_VALUE, 2),
        WIDGET_PROVIDER(24, Integer.MAX_VALUE, 2),
        BOOT_RECEIVER(24, Integer.MAX_VALUE, 3);

        private static final /* synthetic */ EnumEntries gmjo = EnumEntriesKt.enumEntries(aatfw());

        /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
        private final int minSdk;

        /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
        private final int maxSdk;

        /* JADX INFO: renamed from: fpekqu, reason: from kotlin metadata */
        private final int effectiveness;

        aatfw(int i, int i2, int i3) {
            this.minSdk = i;
            this.maxSdk = i2;
            this.effectiveness = i3;
        }

        public static EnumEntries<aatfw> acgpossk() {
            return gmjo;
        }

        /* JADX INFO: renamed from: abwuff, reason: from getter */
        public final int getEffectiveness() {
            return this.effectiveness;
        }

        /* JADX INFO: renamed from: adwzbugqk, reason: from getter */
        public final int getMaxSdk() {
            return this.maxSdk;
        }

        /* JADX INFO: renamed from: afiwz, reason: from getter */
        public final int getMinSdk() {
            return this.minSdk;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class abwuff {
        public static final /* synthetic */ int[] aatfw;

        static {
            int[] iArr = new int[aatfw.values().length];
            try {
                iArr[aatfw.WORK_MANAGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[aatfw.JOB_SCHEDULER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[aatfw.ALARM_EXACT_CHAIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[aatfw.CONTENT_PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[aatfw.MEDIA_ROUTE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[aatfw.MEDIA_BROWSER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[aatfw.FCM_WAKE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[aatfw.DEVICE_ADMIN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[aatfw.OOM_PROTECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[aatfw.NOTIFICATION_LISTEN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[aatfw.TILE_SERVICE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[aatfw.WIDGET_PROVIDER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[aatfw.BOOT_RECEIVER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[aatfw.WAKE_LOCK.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[aatfw.DUAL_PROCESS_AIDL.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[aatfw.SILENT_AUDIO.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[aatfw.MEDIA_STORE_OBSERVE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            aatfw = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wave.zero.flow.keepalive.acgpossk$acgpossk, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class C0020acgpossk<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((aatfw) t2).getEffectiveness()), Integer.valueOf(((aatfw) t).getEffectiveness()));
        }
    }

    private acgpossk() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence adwzbugqk(aatfw it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.name();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:8:0x001c, B:9:0x0026, B:11:0x002c, B:15:0x0039, B:18:0x003e, B:20:0x0042, B:22:0x0048, B:24:0x004e), top: B:58:0x001c }] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v9 java.lang.Object, still in use, count: 2, list:
          (r8v9 java.lang.Object) from 0x0039: PHI (r8 I:??) = (r8v4 java.lang.Object), (r8v9 java.lang.Object) binds: [B:14:0x0038, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]
          (r8v9 java.lang.Object) from 0x0031: CHECK_CAST (z.Z3) (r8v9 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    private final boolean afsjusblk(android.content.Context r7, com.wave.zero.flow.keepalive.acgpossk.aatfw r8) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.keepalive.acgpossk.afsjusblk(android.content.Context, com.wave.zero.flow.keepalive.acgpossk$aatfw):boolean");
    }

    public final void abwuff(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PlatformAssistDaemon.Companion companion = PlatformAssistDaemon.INSTANCE;
        if (companion.aitdjevuve() || PlatformAssistDaemon.kvko || new File("/data/local/tmp/acc_paused").exists()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        dgfqxwcseg dgfqxwcsegVar = dgfqxwcseg.aatfw;
        Intrinsics.checkNotNull(applicationContext);
        if (!dgfqxwcsegVar.abwuff(applicationContext)) {
            Hb.aatfw.afsjusblk(TAG, "无障碍未运行(设置未启用) 触发恢复");
            fubqnfu.aatfw.adwzbugqk(applicationContext);
            if (initialized.get()) {
                return;
            }
            afiwz(applicationContext);
            return;
        }
        if (companion.afiwz() != null) {
            if (initialized.get()) {
                return;
            }
            afiwz(applicationContext);
        } else {
            Hb.aatfw.afsjusblk(TAG, "无障碍设置已启用但服务实例不存在 启动守护闹钟进行重绑定");
            fubqnfu.aatfw.adwzbugqk(applicationContext);
            if (initialized.get()) {
                return;
            }
            afiwz(applicationContext);
        }
    }

    public final String acgpossk() {
        List list;
        if (!initialized.get()) {
            return "未初始化";
        }
        synchronized (lock) {
            list = CollectionsKt.toList(enabledStrategies);
        }
        int i = Build.VERSION.SDK_INT;
        int size = list.size();
        String strAjtwyktop = CollectionsKt.ajtwyktop(list, null, null, null, new oxc(25), 31);
        StringBuilder sbAitdjevuve = rdhgeljl.aitdjevuve("SDK=", i, size, " 启用", "个: ");
        sbAitdjevuve.append(strAjtwyktop);
        return sbAitdjevuve.toString();
    }

    public final void afiwz(Context context) {
        int size;
        Intrinsics.checkNotNullParameter(context, "context");
        if (initialized.compareAndSet(false, true)) {
            Context applicationContext = context.getApplicationContext();
            int i = Build.VERSION.SDK_INT;
            synchronized (lock) {
                enabledStrategies.clear();
                Unit unit = Unit.INSTANCE;
            }
            aatfw[] aatfwVarArrValues = aatfw.values();
            ArrayList arrayList = new ArrayList();
            for (aatfw aatfwVar : aatfwVarArrValues) {
                if (aatfwVar.getMinSdk() <= i && i <= aatfwVar.getMaxSdk() && aatfwVar.getEffectiveness() > 0) {
                    arrayList.add(aatfwVar);
                }
            }
            List<aatfw> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new C0020acgpossk());
            Hb hb = Hb.aatfw;
            int size2 = listSortedWith.size();
            int length = aatfw.values().length;
            StringBuilder sbAitdjevuve = rdhgeljl.aitdjevuve("SDK=", i, size2, " 适用策略=", "/");
            sbAitdjevuve.append(length);
            hb.adwzbugqk(TAG, sbAitdjevuve.toString());
            for (aatfw aatfwVar2 : listSortedWith) {
                try {
                    Intrinsics.checkNotNull(applicationContext);
                    if (afsjusblk(applicationContext, aatfwVar2)) {
                        synchronized (lock) {
                            try {
                                enabledStrategies.add(aatfwVar2);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        Hb.aatfw.adwzbugqk(TAG, "✓ " + aatfwVar2.name() + " (效果=" + aatfwVar2.getEffectiveness() + ")");
                    } else {
                        continue;
                    }
                } catch (Exception e) {
                    Hb.aatfw.afsjusblk(TAG, rdhgeljl.afiwz("✗ ", aatfwVar2.name(), ": ", e.getMessage()));
                }
            }
            aatfw[] aatfwVarArrValues2 = aatfw.values();
            ArrayList arrayList2 = new ArrayList();
            for (aatfw aatfwVar3 : aatfwVarArrValues2) {
                if (aatfwVar3.getMinSdk() > i || i > aatfwVar3.getMaxSdk() || aatfwVar3.getEffectiveness() <= 0) {
                    arrayList2.add(aatfwVar3);
                }
            }
            synchronized (lock) {
                size = enabledStrategies.size();
            }
            Hb.aatfw.adwzbugqk(TAG, AbstractC0475jj.ahdpsbxig("保活初始化完成 启用=", size, arrayList2.size(), " 跳过="));
        }
    }

    public final void afx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        initialized.set(false);
        Context applicationContext = context.getApplicationContext();
        try {
            WorkManager.getInstance(applicationContext).cancelUniqueWork(WORK_TAG);
        } catch (Exception unused) {
        }
        try {
            Object systemService = applicationContext.getSystemService("jobscheduler");
            JobScheduler jobScheduler = systemService instanceof JobScheduler ? (JobScheduler) systemService : null;
            if (jobScheduler != null) {
                jobScheduler.cancel(JOB_ID);
            }
        } catch (Exception unused2) {
        }
        fubqnfu fubqnfuVar = fubqnfu.aatfw;
        Intrinsics.checkNotNull(applicationContext);
        fubqnfuVar.aatfw(applicationContext);
        com.wave.zero.flow.keepalive.aatfw.aatfw.adwzbugqk();
        Si.aatfw.agdkcbl();
        C0912vp.aatfw.agdkcbl();
        afiwz.INSTANCE.acgpossk(applicationContext);
        synchronized (lock) {
            enabledStrategies.clear();
            Unit unit = Unit.INSTANCE;
        }
    }
}
