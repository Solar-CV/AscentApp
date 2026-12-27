package com.ascent.climb.ui

import android.app.Activity
import android.content.Context
import android.graphics.SurfaceTexture
import android.view.Choreographer
import android.view.MotionEvent
import android.view.TextureView
import androidx.compose.foundation.background
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.withFrameNanos
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.filament.Camera
import com.ascent.climb.R
import com.ascent.climb.data.ProgressStore
import com.ascent.climb.data.achievementById
import com.google.android.filament.Engine
import com.google.android.filament.EntityManager
import com.google.android.filament.Filament
import com.google.android.filament.IndirectLight
import com.google.android.filament.LightManager
import com.google.android.filament.Renderer
import com.google.android.filament.Scene
import com.google.android.filament.SwapChain
import com.google.android.filament.SwapChainFlags
import com.google.android.filament.View
import com.google.android.filament.Viewport
import com.google.android.filament.android.UiHelper
import com.google.android.filament.gltfio.AssetLoader
import com.google.android.filament.gltfio.FilamentAsset
import com.google.android.filament.gltfio.Gltfio
import com.google.android.filament.gltfio.ResourceLoader
import com.google.android.filament.gltfio.UbershaderProvider
import com.google.android.filament.utils.KTX1Loader
import java.nio.ByteBuffer
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.math.tan

/**
 * 徽章墙和个人页使用同名 WebP。打开详情或播放解锁动效时，按成就 ID 加载 GLB。
 * 39 枚 Alpenglow 浮雕和原珠峰地形摆件共用这一份映射。
 */
private val MODEL_OF_ACHIEVEMENT: Map<String, String> = mapOf(
    "altitude_6000" to "badges/altitude_6000.glb",
    "ams_guardian" to "badges/ams_guardian.glb",
    "avalanche_eye" to "badges/avalanche_eye.glb",
    "basecamp_grad" to "badges/basecamp_grad.glb",
    "comeback" to "badges/comeback.glb",
    "crampon_ready" to "badges/crampon_ready.glb",
    "curious_dev" to "badges/curious_dev.glb",
    "days_21" to "badges/days_21.glb",
    "days_7" to "badges/days_7.glb",
    "eight_k_grad" to "badges/eight_k_grad.glb",
    "final_exam" to "badges/final_exam.glb",
    "first_steps" to "badges/first_steps.glb",
    "five_zones" to "badges/five_zones.glb",
    "fourteen_peaks" to "badges/fourteen_peaks.glb",
    "full_route" to "badges/full_route.glb",
    "knot_tied" to "badges/knot_tied.glb",
    "peak_scout" to "badges/peak_scout.glb",
    "perfect_1" to "badges/perfect_1.glb",
    "perfect_15" to "badges/perfect_15.glb",
    "perfect_30" to "badges/perfect_30.glb",
    "perfect_5" to "badges/perfect_5.glb",
    "retreat_wise" to "badges/retreat_wise.glb",
    "review_20" to "badges/review_20.glb",
    "review_clear" to "badges/review_clear.glb",
    "review_first" to "badges/review_first.glb",
    "runs_20" to "badges/runs_20.glb",
    "safety_first" to "badges/safety_first.glb",
    "self_arrest" to "badges/self_arrest.glb",
    "seven_k_grad" to "badges/seven_k_grad.glb",
    "six_k_grad" to "badges/six_k_grad.glb",
    "streak_14" to "badges/streak_14.glb",
    "streak_3" to "badges/streak_3.glb",
    "streak_30" to "badges/streak_30.glb",
    "streak_7" to "badges/streak_7.glb",
    "tech_grad" to "badges/tech_grad.glb",
    "trail_camp" to "badges/trail_camp.glb",
    "trail_finish" to "badges/trail_finish.glb",
    "trail_first" to "badges/trail_first.glb",
    "trail_high" to "badges/trail_high.glb",
    "two_tracks" to "badges/two_tracks.glb",
)

/**
 * 少数模型不是「扁平徽章」，姿态规则不一样，按成就 id 覆盖默认的绕 X +90°。
 *
 * `full_route`（攀登大满贯）是一块珠峰地形摆件：底座躺在 XZ 平面、峰顶朝 +Y、
 * 铭牌朝世界 −X。套徽章那条 X+90° 会把峰顶怼向屏幕、底座立成一堵竖直的墙。
 * 这里跳过 X 轴旋转，改成绕 Y +90° 把 −X 的铭牌转到 +Z 正对镜头。
 */
private data class ModelPose(
    /** 姿态修正，"x+" 是扁平徽章的默认值。 */
    val fix: String = "x+",
    /** 取景距离倍数。为地形摆件和四角较宽的浮雕留出旋转空间。 */
    val fitScale: Float = 1f,
)

private val POSE_OVERRIDE: Map<String, ModelPose> = mapOf(
    "full_route" to ModelPose(fix = "y", fitScale = 1.35f),
    // 方形解锁展台上，将四角较宽的章面倾到 ±26° 后仍需给近侧边角留白。
    "altitude_6000" to ModelPose(fitScale = 1.04f),
    "days_7" to ModelPose(fitScale = 1.04f),
    "ams_guardian" to ModelPose(fitScale = 1.04f),
    "trail_finish" to ModelPose(fitScale = 1.04f),
)

/** 默认模型（POC Activity / 调试直连时用）。 */
private const val MODEL_PATH = "badges/first_steps.glb"

/**
 * 缩放范围：zoom 是「相机距离倍数」，越小越近、越放大。
 * 0.18 相当于约 5.5 倍放大，2.6 是最远（缩到原来的 0.38 倍）。
 * 之前锁在 0.8–1.8，最多只能放大 1.25 倍，真机上牌面小字根本看不清。
 */
private const val ZOOM_MIN = 0.18f
private const val ZOOM_MAX = 2.6f
/** 双指拖动位移与间距变化到这个比例以内，视为「平移查看局部」而不是缩放。 */
private const val PINCH_PAN_RATIO = 0.02f

// 一次触摸手势所处的阶段。分开记状态，而不是靠 pointerCount 现算：
// 双指松开一根手指时 pointerCount 会掉到 1，若按「单指」处理，剩余那根手指
// 的位置和上次的双指中心差一大截，yaw 会瞬间跳一大步、并且带出高速惯性。
private const val GESTURE_NONE = 0
private const val GESTURE_ROTATE = 1
private const val GESTURE_PINCH = 2
/** 双指手势有一根手指抬起后，本次手势剩余阶段冻结（既不转也不缩放）。 */
private const val GESTURE_LOCKED = 3

/** 惯性速度上限（度/帧，60fps 下约 720°/s），避免一次快速拖动把模型甩飞。 */
private const val MAX_SPIN = 12f

/** 提升 glTF 自带点/聚光灯的强度，使其在当前场景曝光下可见。 */
private const val PUNCTUAL_LIGHT_GAIN = 5f
private const val IBL_PATH = "env/studio_ibl.ktx"

/**
 * 泛光默认画质：256 px、MEDIUM、4 级。原来压到 180 / LOW / 3 级是照低端 GPU 猜的，
 * 实测 60–120 fps 的机器完全吃得下；真跑不动会自动降档（见 [adaptQuality]）。
 */
private const val BLOOM_RES = 256
private const val BLOOM_LEVELS_HIGH = 4
private const val BLOOM_STRENGTH = 0.05f

/**
 * 帧时间自适应。首帧后先跳过 [WARMUP_MS] 的预热期 —— 首帧要编译 shader、上传纹理，
 * 那一段动辄上百毫秒，按它判定会在刚打开就把泛光砍掉，而机器其实稳定跑 60/120 fps。
 * 预热之后，平均帧时间连续 [SLOW_WINDOWS] 个统计窗口（约 1.5 s）超过 [SLOW_FRAME_MS]
 * 才降一档：完整 → 低配泛光 → 关泛光。
 */
private const val WARMUP_MS = 2500L
private const val SLOW_FRAME_MS = 50.0
private const val SLOW_WINDOWS = 3

/** 一盏方向光：颜色（线性）、照度（lux）、传播方向（光从反方向打来）。 */
private class DirectionalSpec(
    val r: Float, val g: Float, val b: Float,
    val lux: Float,
    val dx: Float, val dy: Float, val dz: Float
)

/**
 * 五点布光。原来只有一盏主光（66,000 lux）加一盏轮廓光（26,000 lux）：
 * 金属只有一道弧面高光，正面浮雕贴平、顶面与底缘没有交代，
 * 转到侧面时整枚徽章会突然塌成一块深色。
 *
 * 现在拆成五个职责分明的方向：
 *   KEY    左上暖白主光 —— 高光与此前一致，负责"金属感"
 *   TOP    正上方中性 —— 给顶面一条从亮到暗的梯度，边缘立起来
 *   FRONT  正前方柔光 —— 抬亮浮雕与珐琅的正面，最暗处不糊成一片
 *   RIM    右后冷光 —— 把外框从背景里挑出来（深色背景下尤其关键）
 *   BOUNCE 底部暖光 —— 模拟台面反弹，底缘不至于死黑
 *
 * 总照度 90,500 lux，几乎与原来的 92,000 相同：只换分布，不加曝光。
 * 正面柔光刻意压得低（7,000）：它一高，浮雕与顶面就被推平，看着反而更"塑料"。
 * 徽章的观感不应该随背景明暗变化，因此这组参数只有一份。
 */
private val LIGHT_RIG = listOf(
    DirectionalSpec(1.00f, 0.96f, 0.90f, 38000f, -0.38f, -0.70f, -0.60f), // KEY
    DirectionalSpec(0.98f, 0.99f, 1.00f, 20000f, 0.04f, -0.97f, -0.22f),  // TOP
    DirectionalSpec(0.90f, 0.94f, 1.00f, 6000f, 0.06f, -0.05f, -1.00f),   // FRONT
    DirectionalSpec(0.62f, 0.78f, 1.00f, 22000f, 0.58f, -0.16f, 0.80f),   // RIM
    DirectionalSpec(1.00f, 0.84f, 0.66f, 4500f, 0.10f, 0.62f, -0.78f),    // BOUNCE
)

/** 棚拍环境的 3 波段辐照度 SH（由 tools/poc3d/gen_studio_ibl.py 算出，linear）。 */
private val STUDIO_SH = floatArrayOf(
    2.088282f, 2.282543f, 2.600507f,
    0.995556f, 1.079737f, 1.173898f,
    0.507665f, 0.507686f, 0.504159f,
    -0.059955f, -0.011492f, 0.053057f,
    -0.144433f, -0.119596f, -0.084267f,
    0.485929f, 0.498635f, 0.498646f,
    -0.196516f, -0.208764f, -0.228055f,
    -0.184369f, -0.136366f, -0.070259f,
    -0.449479f, -0.413325f, -0.372863f,
)

/** 引擎与环境光全局复用。每个展示页独占使用中的模型。 */
private object Badge3D {
    var appContext: Context? = null

    private fun prefs(context: Context) =
        context.getSharedPreferences("poc3d", Context.MODE_PRIVATE)

    /** 默认 GLES。Mali（麒麟）的 Vulkan 驱动容易在原生层直接 abort，POC 先走稳的一条。 */
    fun useVulkan(context: Context) = prefs(context).getBoolean("use_vulkan", false)
    fun setUseVulkan(context: Context, value: Boolean) =
        prefs(context).edit().putBoolean("use_vulkan", value).apply()

    /** 环境光开关：用来隔离「崩溃是不是 IBL 引起的」。 */
    fun useIbl(context: Context) = prefs(context).getBoolean("use_ibl", true)
    fun setUseIbl(context: Context, value: Boolean) =
        prefs(context).edit().putBoolean("use_ibl", value).apply()

    /**
     * MSAA 4x 创建失败过的标记。某些驱动（尤其部分 Mali）对多重采样窗口支持不稳，
     * 失败一次就记住，之后的视图直接走无 MSAA，避免每开一个徽章都失败一次。
     */
    fun msaaFailed(context: Context) = prefs(context).getBoolean("msaa_failed", false)
    fun markMsaaFailed(context: Context) =
        prefs(context).edit().putBoolean("msaa_failed", true).apply()

    /**
     * 阶段埋点。原生 abort（SIGABRT/SIGSEGV）拿不到 Java 栈，
     * 这里每一步立即 commit 到 SharedPreferences，重进页面即可看到死在哪。
     */
    fun markStage(context: Context, stage: String) {
        prefs(context).edit().putString("last_stage", stage).commit()
    }

    fun lastStage(context: Context): String =
        prefs(context).getString("last_stage", "（无记录）") ?: "（无记录）"

    val engine: Engine by lazy {
        initJni()
        val ctx = appContext
        if (ctx != null && useVulkan(ctx)) Engine.create(Engine.Backend.VULKAN)
        else Engine.create(Engine.Backend.OPENGL)
    }

    /**
     * 三个 jni 库都要显式加载，Filament 不会自动 loadLibrary：
     *   filament-jni（Filament.init）、gltfio-jni（Gltfio.init）、filament-utils-jni（无 init 入口）
     * 漏掉任何一个都会在用到时才抛 UnsatisfiedLinkError，表现为"点进去就崩"。
     */
    private fun initJni() {
        Filament.init()
        Gltfio.init()
        runCatching { System.loadLibrary("filament-utils-jni") }
    }

    private val materialProvider by lazy { UbershaderProvider(engine) }
    private val loader by lazy { AssetLoader(engine, materialProvider, EntityManager.get()) }
    private val resourceLoader by lazy { ResourceLoader(engine) }

    // 只缓存退出展示页后归还的模型，最多保留徽章墙的一行。
    // 正在渲染的实体不能被其他视图改写变换，也不能随缓存淘汰。
    private const val MAX_IDLE_MODELS = 4
    private val idleModels = LinkedHashMap<String, FilamentAsset>()
    private var ibl: IndirectLight? = null
    private var iblTried = false

    fun indirectLight(): IndirectLight? {
        if (!iblTried) {
            iblTried = true
            val ctx = appContext
            ibl = runCatching {
                if (ctx == null) return null
                if (!useIbl(ctx)) return null
                val buf = directBuffer(ctx, IBL_PATH) ?: return null
                val tex = KTX1Loader.createTexture(
                    engine, buf, KTX1Loader.Options().apply { srgb = true }
                )
                IndirectLight.Builder()
                    .reflections(tex)
                    .irradiance(3, STUDIO_SH)
                    .intensity(38000f)
                    .build(engine)
            }.onSuccess { android.util.Log.i("POC3D", "IBL ready") }.onFailure {
                if (ctx != null) {
                    markStage(ctx, "X IBL 失败: ${it.javaClass.simpleName}: ${it.message}")
                    android.util.Log.e("POC3D", "IBL failed", it)
                }
            }.getOrNull()
        }
        return ibl
    }

    fun acquireModel(path: String): FilamentAsset? {
        idleModels.remove(path)?.let { return it }
        val ctx = appContext ?: return null
        val buf = directBuffer(ctx, path) ?: return null
        val asset = runCatching { loader.createAsset(buf) }.getOrNull() ?: return null
        return runCatching {
            resourceLoader.loadResources(asset)
            asset.releaseSourceData()
            asset
        }.onFailure {
            loader.destroyAsset(asset)
            android.util.Log.e("POC3D", "Cannot load $path", it)
        }.getOrNull()
    }

    fun recycleModel(path: String, asset: FilamentAsset) {
        idleModels.remove(path)?.let { loader.destroyAsset(it) }
        idleModels[path] = asset
        if (idleModels.size > MAX_IDLE_MODELS) {
            val oldest = idleModels.keys.first()
            idleModels.remove(oldest)?.let { loader.destroyAsset(it) }
        }
    }

    fun backendName(): String = runCatching { engine.backend.name }.getOrDefault("?")
}

private fun directBuffer(context: Context, path: String): ByteBuffer? = runCatching {
    context.assets.open(path).use { input ->
        val bytes = input.readBytes()
        ByteBuffer.allocateDirect(bytes.size).apply {
            put(bytes)
            rewind()
        }
    }
}.getOrNull()

// ---------------------------------------------------------------- 矩阵工具

private fun identity(): FloatArray = floatArrayOf(
    1f, 0f, 0f, 0f,
    0f, 1f, 0f, 0f,
    0f, 0f, 1f, 0f,
    0f, 0f, 0f, 1f
)

/** 列主序相乘：out = a * b。 */
private fun multiply(a: FloatArray, b: FloatArray): FloatArray {
    val out = FloatArray(16)
    for (c in 0 until 4) {
        for (r in 0 until 4) {
            var sum = 0f
            for (k in 0 until 4) sum += a[k * 4 + r] * b[c * 4 + k]
            out[c * 4 + r] = sum
        }
    }
    return out
}

private fun rotationY(degrees: Float): FloatArray {
    val rad = Math.toRadians(degrees.toDouble())
    val c = cos(rad).toFloat()
    val s = sin(rad).toFloat()
    return floatArrayOf(
        c, 0f, -s, 0f,
        0f, 1f, 0f, 0f,
        s, 0f, c, 0f,
        0f, 0f, 0f, 1f
    )
}

private fun rotationX(degrees: Float): FloatArray {
    val rad = Math.toRadians(degrees.toDouble())
    val c = cos(rad).toFloat()
    val s = sin(rad).toFloat()
    return floatArrayOf(
        1f, 0f, 0f, 0f,
        0f, c, s, 0f,
        0f, -s, c, 0f,
        0f, 0f, 0f, 1f
    )
}

private fun rotationZ(degrees: Float): FloatArray {
    val rad = Math.toRadians(degrees.toDouble())
    val c = cos(rad).toFloat()
    val s = sin(rad).toFloat()
    return floatArrayOf(
        c, s, 0f, 0f,
        -s, c, 0f, 0f,
        0f, 0f, 1f, 0f,
        0f, 0f, 0f, 1f
    )
}

private fun scaling(s: Float): FloatArray = floatArrayOf(
    s, 0f, 0f, 0f,
    0f, s, 0f, 0f,
    0f, 0f, s, 0f,
    0f, 0f, 0f, 1f
)

private fun translation(x: Float, y: Float, z: Float): FloatArray = floatArrayOf(
    1f, 0f, 0f, 0f,
    0f, 1f, 0f, 0f,
    0f, 0f, 1f, 0f,
    x, y, z, 1f
)

// ---------------------------------------------------------------- 渲染器

/**
 * 一个 TextureView 对应一个渲染器。Scene / View / Camera 随页面销毁，
 * Engine 与 glb、IBL 复用。
 */
private class Badge3DRenderer(
    private val textureView: TextureView,
    private val modelPath: String,
    private val startNanos: Long,
    private val onStats: (String) -> Unit,
    private val onReady: () -> Unit
) {
    private val engine = Badge3D.engine
    private val uiHelper = UiHelper(UiHelper.ContextErrorPolicy.DONT_CHECK).apply {
        setOpaque(false)
    }
    private val renderer: Renderer = engine.createRenderer()
    private val scene: Scene = engine.createScene()
    private val view: View = engine.createView()
    private val cameraEntity = EntityManager.get().create()
    private val camera: Camera = engine.createCamera(cameraEntity)
    private val stageLights = mutableListOf<Int>()
    private var model: FilamentAsset? = null
    private var released = false

    /**
     * 本次视图是否用 4x MSAA。
     * 徽章轮廓在高分屏上原本是硬锯齿轮廓，4x 之后边缘平滑一档。
     * 先过 Filament 的能力查询，历史上失败过就直接不试。
     */
    private var msaaOn: Boolean = runCatching {
        val ctx = textureView.context.applicationContext
        !Badge3D.msaaFailed(ctx) && SwapChain.isMSAASwapChainSupported(engine, 4)
    }.getOrDefault(false)

    private var swapChain: SwapChain? = null
    private var running = false
    private var rootInstance = 0
    private var baseMatrix = identity()
    private var objectRadius = 1f

    // 交互状态
    private var yaw = 18f
    private var pitch = -10f
    private var spinVelocity = 0f
    private var autoSpin = true
    private var spinPhase = 0f
    private var zoom = 1f
    /** 按模型设置的取景距离倍数，见 [POSE_OVERRIDE]。 */
    private var frameScale = 1f
    private var lastAspect = 1f
    private var pinchBase = 1f
    // 平移（放大后看局部）：相机在观察平面内的偏移，单位与世界坐标一致
    private var panX = 0f
    private var panY = 0f
    private var lastTapAt = 0L
    private var lastTouchAt = System.currentTimeMillis()
    private var lastX = 0f
    private var lastY = 0f
    private var dragging = false
    private var gesture = GESTURE_NONE
    /** 本次手势是否发生过双指操作：是则抬起时不留惯性。 */
    private var pinched = false

    // 统计
    private var frameSubmitted = false
    private var firstFrameMs = -1.0
    private var firstFrameAtMs = 0L          // 首帧的墙钟时间：预热期从这一刻开始算
    private var slowWindows = 0              // 连续超时窗口数
    private var bloomStage = 0               // 0 完整泛光 / 1 低配泛光 / 2 关泛光
    private var lastFrameNanos = 0L
    private var prevReportNanos = 0L
    private var frameAccum = 0.0
    private var frameCount = 0
    private var reportedAt = 0L

    private val frameCallback = object : Choreographer.FrameCallback {
        override fun doFrame(frameTimeNanos: Long) {
            if (!running) return
            renderFrame(frameTimeNanos)
            Choreographer.getInstance().postFrameCallback(this)
        }
    }

    fun start() {
        val app = textureView.context.applicationContext
        Badge3D.markStage(app, "2 渲染器已建（Engine $badgeBackendLabel）")

        uiHelper.setRenderCallback(object : UiHelper.RendererCallback {
            override fun onNativeWindowChanged(surface: android.view.Surface) {
                if (released) return
                Badge3D.markStage(app, "6 拿到 Surface")
                swapChain?.let { engine.destroySwapChain(it) }
                // MSAA 4x：只影响描边与金属边缘的锯齿，画面内容不变。
                // 万一驱动不接受带标志的交换链，就退回无 MSAA 并把失败记下来，
                // 不能因为一个抗锯齿参数让整个徽章渲染不出来。
                swapChain = runCatching {
                    if (msaaOn) engine.createSwapChain(surface, SwapChainFlags.CONFIG_MSAA_4_SAMPLES)
                    else engine.createSwapChain(surface)
                }.getOrElse { err ->
                    msaaOn = false                    // 本视图也改回无 MSAA，状态串才不会谎报
                    Badge3D.markMsaaFailed(app)
                    Badge3D.markStage(app, "X MSAA 失败（${err.javaClass.simpleName}），回退无 MSAA")
                    engine.createSwapChain(surface)
                }
                Badge3D.markStage(
                    app,
                    if (msaaOn) "7 SwapChain 已建（MSAA 4x）" else "7 SwapChain 已建（无 MSAA）"
                )
            }

            override fun onDetachedFromSurface() {
                swapChain?.let {
                    engine.destroySwapChain(it)
                    engine.flushAndWait()
                }
                swapChain = null
            }

            override fun onResized(width: Int, height: Int) {
                if (released || width <= 0 || height <= 0) return
                android.util.Log.i("POC3D", "onResized ${width}x${height} aspect=${width.toFloat()/height}")
                view.viewport = Viewport(0, 0, width, height)
                lastAspect = width.toFloat() / height.toFloat()
                camera.setProjection(32.0, lastAspect.toDouble(), 0.05, 50.0, Camera.Fov.VERTICAL)
                applyCamera()
            }
        })

        renderer.clearOptions = Renderer.ClearOptions().apply {
            clear = true
            clearColor = doubleArrayOf(0.0, 0.0, 0.0, 0.0)
        }
        // 透明底：关掉后处理（tonemap 会把 alpha 写成 1），并按半透明合成
        view.blendMode = View.BlendMode.TRANSLUCENT

        runCatching { buildScene() }.onFailure {
            Badge3D.markStage(app, "X 场景构建失败: ${it.javaClass.simpleName}")
            onStats("场景构建失败：${it.message}")
            return
        }

        if (model == null) return
        running = true
        uiHelper.attachTo(textureView)
        // endFrame 只提交绘制，冷启动编译着色器时，纹理可能还没变。
        // 转发 UiHelper 的整个 Surface 生命周期，首个画面可见后再撤下缩略图。
        textureView.surfaceTextureListener?.let { delegate ->
            textureView.surfaceTextureListener = object : TextureView.SurfaceTextureListener by delegate {
                override fun onSurfaceTextureUpdated(surface: SurfaceTexture) {
                    delegate.onSurfaceTextureUpdated(surface)
                    if (!running || !frameSubmitted || firstFrameMs >= 0.0) return
                    firstFrameMs = (System.nanoTime() - startNanos) / 1e6
                    firstFrameAtMs = System.currentTimeMillis()
                    onReady()
                    Badge3D.markStage(app, "OK 首帧完成（%.0f ms）".format(firstFrameMs))
                }
            }
        }
        Badge3D.markStage(app, "8 已挂载，等待首帧")
        Choreographer.getInstance().postFrameCallback(frameCallback)
    }

    private val badgeBackendLabel: String get() = runCatching { Badge3D.backendName() }.getOrDefault("?")

    fun stop() {
        if (released) return
        released = true
        running = false
        Choreographer.getInstance().removeFrameCallback(frameCallback)
        textureView.setOnTouchListener(null)
        uiHelper.detach()
        swapChain?.let { engine.destroySwapChain(it) }
        swapChain = null

        // 先解除场景引用，再归还 GLB。自带的灯属于模型，仅释放本页创建的布光。
        engine.destroyView(view)
        engine.destroyRenderer(renderer)
        engine.destroyScene(scene)
        engine.destroyCameraComponent(cameraEntity)
        val entities = EntityManager.get()
        entities.destroy(cameraEntity)
        stageLights.forEach { light ->
            engine.destroyEntity(light)
            entities.destroy(light)
        }
        model?.let { Badge3D.recycleModel(modelPath, it) }
        model = null
    }

    private fun buildScene() {
        val app = textureView.context.applicationContext
        val asset = Badge3D.acquireModel(modelPath).also { model = it }

        // 无论模型是否加载成功，view 必须带相机，否则渲染器会在原生层直接 abort
        view.scene = scene
        view.camera = camera
        // 泛光：自发光（灯笼 / 星点 / 镜片）才真正"发光"，否则只是一块亮色
        applyBloomOptions()
        camera.setProjection(32.0, 1.0, 0.05, 50.0, Camera.Fov.VERTICAL)
        applyCamera()

        if (asset == null) {
            Badge3D.markStage(app, "X glb 加载失败")
            onStats("glb 加载失败")
            return
        }
        Badge3D.markStage(app, "3 glb 已加载")

        scene.addEntities(asset.entities)
        // glTF 的 KHR_lights_punctual（例如 peak_scout 观测镜的聚光）不会随
        // 根实体自动进场景，必须单独把光源实体加进去，否则模型自带的光就丢了。
        runCatching {
            val lights = asset.lightEntities
            android.util.Log.i(
                "POC3D",
                "entities=${asset.entities.size} lights=${lights.size} renderables=${asset.renderableEntities.size}"
            )
            val lm = engine.lightManager
            lights.forEach { entity ->
                scene.addEntity(entity)
                // 关键：模型里的聚光灯是按 Blender 场景曝光的（如 54 cd），
                // 而本场景主光是 66000 lux，量级差几个数量级，不放大等于没开。
                val inst = lm.getInstance(entity)
                if (inst != 0) {
                    val raw = lm.getIntensity(inst)
                    lm.setIntensity(inst, raw * PUNCTUAL_LIGHT_GAIN)
                    val pos = lm.getPosition(inst, FloatArray(3))
                    val dir = lm.getDirection(inst, FloatArray(3))
                    // 位置/朝向直接决定光斑能不能落到徽章上，打点便于真机排查
                    android.util.Log.i(
                        "POC3D",
                        "light type=${lm.getType(inst)} raw=$raw -> ${raw * PUNCTUAL_LIGHT_GAIN} " +
                            "pos=${pos.toList()} dir=${dir.toList()}"
                    )
                }
            }
        }.onFailure { android.util.Log.e("POC3D", "light entity failure", it) }
        val ibl = Badge3D.indirectLight()
        ibl?.let { scene.indirectLight = it }
        Badge3D.markStage(app, if (ibl != null) "4 IBL 已建" else "4 IBL 跳过")

        // 布光：见文件末尾的 LIGHT_RIG。单盏主光只能给出金属的一道弧面高光，
        // 顶面、正面浮雕、底缘全是平的；拆成五点后每个朝向都有交代。
        LIGHT_RIG.forEach { spec ->
            val e = EntityManager.get().create()
            stageLights.add(e)
            LightManager.Builder(LightManager.Type.DIRECTIONAL)
                .color(spec.r, spec.g, spec.b)
                .intensity(spec.lux)
                .direction(spec.dx, spec.dy, spec.dz)
                .castShadows(false)
                .build(engine, e)
            scene.addEntity(e)
        }

        // 归一化 + 姿态修正：
        // Blender 是 Z-up，glTF 导出后模型躺在 XZ 平面（正面朝 +Y），
        // 这里绕 X 轴 +90° 把它立起来，正面朝向相机（+Z），浮雕朝观众凸出。
        val bbox = asset.boundingBox
        val center = bbox.center
        val half = bbox.halfExtent
        val maxHalf = max(half[0], max(half[1], half[2])).coerceAtLeast(1e-5f)
        val scale = 0.5f / maxHalf
        objectRadius = maxHalf * scale
        android.util.Log.i(
            "POC3D",
            "bbox center=${center.toList()} half=${half.toList()} scale=$scale"
        )
        val intentFix = runCatching {
            (textureView.context as? android.app.Activity)?.intent?.getStringExtra("fix")
        }.getOrNull()
        runCatching {
            (textureView.context as? android.app.Activity)?.intent?.getFloatExtra("zoom", 1f)
        }.getOrNull()?.let { zoom = it.coerceIn(ZOOM_MIN, ZOOM_MAX) }
        // 调试平移：--ef panx 0.1 --ef pany -0.05（世界单位）
        val act = textureView.context as? android.app.Activity
        panX = act?.intent?.getFloatExtra("panx", 0f) ?: 0f
        panY = act?.intent?.getFloatExtra("pany", 0f) ?: 0f
        val badgeId = modelPath.substringAfterLast('/').substringBeforeLast('.')
        val pose = POSE_OVERRIDE[badgeId]
        frameScale = pose?.fitScale ?: 1f
        val fix = intentFix ?: pose?.fix ?: "x+"
        val fixMatrix = when (fix) {
            "none" -> identity()
            "x-" -> rotationX(-90f)
            "y" -> rotationY(90f)
            "z" -> rotationZ(90f)
            else -> rotationX(90f)
        }
        android.util.Log.i("POC3D", "fix=$fix")
        baseMatrix = multiply(
            fixMatrix,
            multiply(scaling(scale), translation(-center[0], -center[1], -center[2]))
        )

        val tm = engine.transformManager
        rootInstance = tm.getInstance(asset.root)
        if (rootInstance != 0) tm.setTransform(rootInstance, baseMatrix)
        Badge3D.markStage(app, "5 场景已就绪（三角面 ${asset.entities.size} 实体）")
    }

    /**
     * 按视口宽高比自适应取景：竖屏时水平方向更窄，必须用水平约束反推距离，
     * 否则徽章会在左右被裁掉（POC 第一版就是这么翻车的）。
     */
    private fun applyCamera() {
        val halfTan = tan(Math.toRadians(32.0 / 2.0)).toFloat()
        val aspect = lastAspect.coerceIn(0.2f, 5f)
        val fitY = 0.5f / halfTan
        val fitX = 0.5f / (halfTan * aspect)
        val dist = max(fitY, fitX) * 1.18f * zoom * frameScale
        // 相机在观察平面内平移：拖动时让画面跟着手指走，从而查看放大后的局部
        camera.setModelMatrix(translation(panX, panY, dist))
    }

    private fun applyTransform() {
        if (rootInstance == 0) return
        val rotation = multiply(rotationY(yaw), rotationX(pitch))
        engine.transformManager.setTransform(rootInstance, multiply(rotation, baseMatrix))
    }

    private fun renderFrame(frameTimeNanos: Long) {
        val sc = swapChain ?: return
        advance(frameTimeNanos)

        if (!view.hasCamera()) return
        if (renderer.beginFrame(sc, frameTimeNanos)) {
            renderer.render(view)
            renderer.endFrame()
            frameSubmitted = true
        }
        report(frameTimeNanos)
    }

    private fun advance(frameTimeNanos: Long) {
        val now = System.currentTimeMillis()
        val dt = if (lastFrameNanos == 0L) 0.016f
        else ((frameTimeNanos - lastFrameNanos) / 1e9f).coerceIn(0.001f, 0.05f)
        lastFrameNanos = frameTimeNanos

        if (!dragging) {
            // 惯性衰减 → 静止 3 秒后自动慢转（"活着"的观感主要来自这里）
            if (abs(spinVelocity) > 0.02f) {
                yaw += spinVelocity * dt * 60f
                spinVelocity *= 0.92f
            } else if (autoSpin && zoom > 0.92f && now - lastTouchAt > 3000L) {
                // 放大查看时不自动摆：用户正盯着某处小字，画面自己动起来会很难受
                // 自动展示以正面为主，保留名称所对应的图案。
                // 手动拖动可查看背面的收藏编号与刻字。
                //
                // 从用户停下的角度「平滑」走回摆动区间：直接赋值会让模型从任意角度
                // 瞬间跳到 18°，看起来就是「突然高速转一下」。
                spinPhase += dt
                val target = 18f + sin(spinPhase * 0.9f) * 22f
                val delta = ((target - yaw + 540f) % 360f) - 180f
                yaw += delta * min(1f, dt * 3.5f)
                spinVelocity = 0f
            }
        }
        applyTransform()
        applyCamera()
        if (yaw > 360f) yaw -= 360f
        if (yaw < -360f) yaw += 360f
    }

    private fun report(frameTimeNanos: Long) {
        if (prevReportNanos != 0L) {
            frameAccum += (frameTimeNanos - prevReportNanos) / 1e6
            frameCount++
        }
        prevReportNanos = frameTimeNanos

        val nowMs = System.currentTimeMillis()
        if (reportedAt == 0L) reportedAt = nowMs
        if (nowMs - reportedAt < 500L || frameCount == 0) return

        val ms = frameAccum / frameCount
        val fps = if (ms > 0.0) 1000.0 / ms else 0.0
        adaptQuality(nowMs, ms)
        onStats(
            "%.1f fps · %.1f ms/帧 · 首帧 %.0f ms · %s · %s · %s · 放大 ×%.1f".format(
                fps, ms, firstFrameMs.coerceAtLeast(0.0), bloomLabel, aaLabel,
                Badge3D.backendName(), 1f / zoom
            )
        )
        frameAccum = 0.0
        frameCount = 0
        reportedAt = nowMs
    }

    private val bloomLabel: String
        get() = when (bloomStage) {
            0 -> "泛光高"
            1 -> "泛光低"
            else -> "泛光关"
        }

    private val aaLabel: String
        get() = if (msaaOn) "MSAA 4x" else "无 MSAA"

    /**
     * 帧时间自适应，只在真的撑不住时降档，平时保持最高画质：
     * 完整（256 px / MEDIUM / 4 级）→ 低配（180 px / LOW / 3 级）→ 关闭。
     *
     * 两个刻意的宽松处理：
     * 1) 首帧后 [WARMUP_MS] 内不判定 —— 首帧与紧接着的几帧包含 shader 编译和纹理上传，
     *    麒麟 985 这类机器会先慢一拍再稳定跑到 60 fps，按预热期判会白砍泛光。
     * 2) 阈值 50 ms（20 fps）且要连续 [SLOW_WINDOWS] 个窗口，偶发掉帧不降档。
     */
    private fun adaptQuality(nowMs: Long, ms: Double) {
        if (firstFrameAtMs == 0L || nowMs - firstFrameAtMs < WARMUP_MS) return
        if (ms <= SLOW_FRAME_MS) {
            slowWindows = 0
            return
        }
        slowWindows++
        if (slowWindows < SLOW_WINDOWS) return
        slowWindows = 0
        when (bloomStage) {
            0 -> {
                bloomStage = 1
                applyBloomOptions()
                android.util.Log.i("POC3D", "bloom -> low, ${ms}ms/frame")
            }
            1 -> {
                bloomStage = 2
                applyBloomOptions()
                android.util.Log.i("POC3D", "bloom off, ${ms}ms/frame")
            }
        }
    }

    /** 按当前档位重建泛光参数。Camera / View 是可复用的，改选项不需要重建场景。 */
    private fun applyBloomOptions() {
        view.bloomOptions = View.BloomOptions().apply {
            enabled = bloomStage < 2
            // 泛光只让自发光（灯笼 / 星点 / 镜片）溢出成光晕，不需要很强的强度
            strength = BLOOM_STRENGTH
            threshold = true
            if (bloomStage == 0) {
                quality = View.QualityLevel.MEDIUM
                resolution = BLOOM_RES
                levels = BLOOM_LEVELS_HIGH
            } else {
                quality = View.QualityLevel.LOW
                resolution = 180
                levels = 3
            }
        }
    }

    fun onTouch(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                dragging = true
                gesture = GESTURE_ROTATE
                pinched = false
                lastX = event.x
                lastY = event.y
                pinchBase = distanceOf(event)
                lastTouchAt = System.currentTimeMillis()
                spinVelocity = 0f
                // 双击复位：回到默认取景（缩放和平移都归零）
                val now = System.currentTimeMillis()
                if (now - lastTapAt < 280L) {
                    zoom = 1f
                    panX = 0f
                    panY = 0f
                    applyCamera()
                }
                lastTapAt = now
            }

            MotionEvent.ACTION_POINTER_DOWN -> {
                gesture = GESTURE_PINCH
                pinched = true
                spinVelocity = 0f
                pinchBase = distanceOf(event)
                if (event.pointerCount >= 2) {
                    lastX = (event.getX(0) + event.getX(1)) * 0.5f
                    lastY = (event.getY(0) + event.getY(1)) * 0.5f
                }
            }

            MotionEvent.ACTION_MOVE -> {
                lastTouchAt = System.currentTimeMillis()
                when (gesture) {
                    GESTURE_PINCH -> {
                        if (event.pointerCount < 2) return true
                        val d = distanceOf(event)
                        val cx = (event.getX(0) + event.getX(1)) * 0.5f
                        val cy = (event.getY(0) + event.getY(1)) * 0.5f
                        val ratio = if (pinchBase > 0f) abs(1f - d / pinchBase) else 0f
                        if (pinchBase > 0f && d > 0f && ratio > PINCH_PAN_RATIO) {
                            zoom = (zoom * (pinchBase / d)).coerceIn(ZOOM_MIN, ZOOM_MAX)
                            pinchBase = d
                        } else {
                            // 两指间距基本没变 → 平移查看局部
                            val worldPerPx = worldPerPixel()
                            panX -= (cx - lastX) * worldPerPx
                            panY += (cy - lastY) * worldPerPx
                            clampPan()
                        }
                        lastX = cx
                        lastY = cy
                        applyCamera()
                    }

                    GESTURE_ROTATE -> {
                        val dx = event.x - lastX
                        val dy = event.y - lastY
                        // 反向手感：向右/向下拖动，徽章朝同方向转
                        yaw += dx * 0.42f
                        pitch = (pitch + dy * 0.26f).coerceIn(-26f, 26f)
                        // 只记速度，不在这里判方向；异常大的位移（例如跨手势跳变）不当作惯性
                        spinVelocity = if (abs(dx) < 80f) {
                            (dx * 0.42f).coerceIn(-MAX_SPIN, MAX_SPIN)
                        } else 0f
                        lastX = event.x
                        lastY = event.y
                    }

                    // GESTURE_LOCKED：双指刚松开一根，剩下那根不再驱动旋转
                    else -> Unit
                }
            }

            MotionEvent.ACTION_POINTER_UP -> {
                // 关键：不要在剩余手指上继续当单指旋转，直接冻结到全部抬起为止
                gesture = GESTURE_LOCKED
                spinVelocity = 0f
            }

            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                dragging = false
                gesture = GESTURE_NONE
                if (pinched) spinVelocity = 0f   // 缩放/平移过的手势不留惯性
                pinched = false
                lastTouchAt = System.currentTimeMillis()
            }
        }
        return true
    }

    private fun distanceOf(event: MotionEvent): Float {
        if (event.pointerCount < 2) return 0f
        return hypot(event.getX(1) - event.getX(0), event.getY(1) - event.getY(0))
    }

    /** 当前取景下，一个屏幕像素对应多少世界单位（供平移换算）。 */
    private fun worldPerPixel(): Float {
        // 与 applyCamera 用同一套距离公式，否则竖屏下平移会比手指慢
        val halfTan = tan(Math.toRadians(32.0 / 2.0)).toFloat()
        val aspect = lastAspect.coerceIn(0.2f, 5f)
        val dist = max(0.5f / halfTan, 0.5f / (halfTan * aspect)) * 1.18f * zoom * frameScale
        val h = textureView.height.coerceAtLeast(1)
        return (2f * dist * halfTan) / h
    }

    /** 平移限位：别把物件拖出视野，拖太远就再也找不回来了。 */
    private fun clampPan() {
        val limit = 1.1f * zoom + 0.15f
        panX = panX.coerceIn(-limit, limit)
        panY = panY.coerceIn(-limit, limit)
    }
}

// ---------------------------------------------------------------- Compose 封装

private val INK = Color(0xFF14232A)
private val INK2 = Color(0xFF455963)
private val INK3 = Color(0xFF6E808A)

/** 每个原生视图持有自己的渲染器，重组换章时释放的始终是离场的那一枚。 */
private class BadgeTextureView(context: Context) : TextureView(context) {
    lateinit var badgeRenderer: Badge3DRenderer
}

@Composable
private fun Badge3DView(
    modelPath: String,
    modifier: Modifier = Modifier,
    onStats: (String) -> Unit = {},
    onReady: () -> Unit = {}
) {
    // 换模型必须重建 TextureView：渲染器在构造时就把 modelPath 固化成场景了，
    // 只换参数的话旧模型会一直留在画面里（连续播解锁弹窗时表现为两个徽章叠着）。
    key(modelPath) {
        AndroidView(
            modifier = modifier,
            factory = { ctx ->
                val app = ctx.applicationContext
                // 埋点要在 Engine 创建（渲染器构造）之前落盘
                Badge3D.markStage(app, "1 开始创建渲染器")
                Badge3D.appContext = app
                BadgeTextureView(ctx).apply {
                    isOpaque = false
                    val t0 = System.nanoTime()
                    val r = Badge3DRenderer(this, modelPath, t0, onStats, onReady)
                    badgeRenderer = r
                    setOnTouchListener { _, event -> r.onTouch(event) }
                    r.start()
                }
            },
            onRelease = { it.badgeRenderer.stop() }
        )
    }
}

/**
 * 图片假 3D：没有 glb 的成就先用这张定稿图做透视旋转。
 *
 * 用 graphicsLayer 的 rotationX/rotationY + cameraDistance 得到真透视，
 * 不用建模型也不需要引擎；摆动限制在 ±55°，避免转出背面（背面会是镜像）。
 */
@Composable
private fun FakeBadge3D(res: Int, modifier: Modifier = Modifier) {
    var yaw by remember { mutableFloatStateOf(16f) }
    var pitch by remember { mutableFloatStateOf(-8f) }
    var auto by remember { mutableStateOf(true) }
    var lastTouch by remember { mutableLongStateOf(System.currentTimeMillis()) }
    val density = LocalDensity.current.density

    LaunchedEffect(Unit) {
        var t0 = 0L
        while (true) {
            withFrameNanos { now ->
                if (t0 == 0L) t0 = now
                if (auto && System.currentTimeMillis() - lastTouch > 3000L) {
                    val t = (now - t0) / 1e9f
                    yaw = 16f + sin(t * 0.8f) * 24f
                }
            }
        }
    }

    Box(
        modifier = modifier.pointerInput(Unit) {
            detectDragGestures(
                onDragStart = {
                    auto = false
                    lastTouch = System.currentTimeMillis()
                },
                onDragEnd = { lastTouch = System.currentTimeMillis() },
                onDragCancel = { lastTouch = System.currentTimeMillis() },
                onDrag = { change, drag ->
                    change.consume()
                    // 与真实 3D 同一套反向手感
                    yaw = (yaw + drag.x * 0.35f).coerceIn(-55f, 55f)
                    pitch = (pitch + drag.y * 0.22f).coerceIn(-30f, 30f)
                }
            )
        },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(res),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth(0.82f)
                .aspectRatio(1f)
                // 定稿图自带深色底，直接转会像贴了块黑方片；
                // 圆角 + 投影把它变成一张收藏卡片，和亮背景才不打架。
                .shadow(20.dp, squircle(26.dp))
                .graphicsLayer {
                    rotationY = yaw
                    rotationX = pitch
                    cameraDistance = 6f * density
                }
                .clip(squircle(26.dp))
        )
    }
}

/** 该成就是否已有 3D 模型（决定要不要垫浅色底盘）。 */
fun badgeHasModel(achievementId: String): Boolean = MODEL_OF_ACHIEVEMENT.containsKey(achievementId)

/**
 * 统一的徽章展示入口：有 glb 走实时 3D，没有则用定稿图做假 3D。
 * 解锁弹窗、成就测试页、展示页都走这一个函数，避免三处各写一套。
 *
 * 按 achievementId 做 key：同一个组合位置换成就时必须整棵重建。否则上一条的
 * 3D 视图（渲染器已固化模型）与这一条的占位图会同时出现，看起来是两个徽章叠着。
 */
@Composable
fun Badge3DAuto(
    achievementId: String,
    modifier: Modifier = Modifier,
    onStats: (String) -> Unit = {},
    onReady: () -> Unit = {}
) {
    key(achievementId) {
        val modelPath = MODEL_OF_ACHIEVEMENT[achievementId]
        if (modelPath != null) {
            Badge3DView(modelPath, modifier, onStats, onReady)
        } else {
            val res = badgeRes(achievementId)
            if (res != null) {
                LaunchedEffect(Unit) { onReady() }
                FakeBadge3D(res, modifier)
            }
        }
    }
}

/**
 * 3D 徽章展示页：同一个入口既服务「已有 glb 的成就」，也服务「只有定稿图的成就」。
 *
 * 背景两张重模糊风景，都是 1080×1920：
 *   badge_bg.jpg       亮色，清晨山脊（`gen_badge_bg.py`）
 *   badge_bg_dark.jpg  暗色，合成波落日（`gen_badge_bg.py --dark`）
 * 默认暗色（金属高光在深底上更立），右上角可切到亮色，选择记在 [ProgressStore.badgeStageBg]。
 * 3D 视图是透明 TextureView，与背景两层独立合成，因此换背景不影响渲染。
 */
@Composable
fun Badge3DStageScreen(
    achievementId: String,
    onBack: () -> Unit
) {
    val ach = remember(achievementId) { achievementById(achievementId) }
    val modelPath = MODEL_OF_ACHIEVEMENT[achievementId]
    var stats by remember { mutableStateOf("") }

    val context = LocalContext.current
    val store = remember { ProgressStore(context) }
    // 帧率、后端、泛光档位那行是调试信息，普通用户看了只会困惑；
    // 只在开发者模式下显示。进页面时读一次即可（这一页停留时间短，不必响应变化）。
    val devMode = remember { store.devUnlocked }
    var bgMode by remember { mutableStateOf(store.badgeStageBg) }
    // 暗色是默认；只有明确选过 "light" 才走亮色。
    // 旧版本存的 "auto"（跟随系统）按暗色处理，见 ProgressStore.badgeStageBg 注释。
    val dark = bgMode != "light"
    // 交叉淡入：两张底图叠着，避免切换时中间闪一帧
    val darkAlpha by animateFloatAsState(
        targetValue = if (dark) 1f else 0f,
        animationSpec = tween(240),
        label = "stageBg"
    )

    val ink = if (dark) Color(0xFFF2F5F8) else INK
    val ink2 = if (dark) Color(0xFFC2CBD5) else INK2

    // 状态栏 / 导航栏跟着背景走，否则深色底下会顶出一条浅灰带。
    // 进入时记住原值，离开这一页再原样还回去——不能只靠上层主题刷新，
    // 那边只在开屏结束时设一次色。
    val view = LocalView.current
    val window = (view.context as? Activity)?.window
    DisposableEffect(Unit) {
        val prevStatus = window?.statusBarColor
        val prevNav = window?.navigationBarColor
        val controller = window?.let { WindowCompat.getInsetsController(it, view) }
        val prevLightStatus = controller?.isAppearanceLightStatusBars
        val prevLightNav = controller?.isAppearanceLightNavigationBars
        onDispose {
            if (window != null) {
                prevStatus?.let { window.statusBarColor = it }
                prevNav?.let { window.navigationBarColor = it }
            }
            prevLightStatus?.let { controller.isAppearanceLightStatusBars = it }
            prevLightNav?.let { controller.isAppearanceLightNavigationBars = it }
        }
    }
    LaunchedEffect(dark) {
        if (window == null) return@LaunchedEffect
        // targetSdk 35+ 强制 edge-to-edge 后这两个属性是 no-op；旧系统上若留不透明色，
        // 会把这一页的背景图在顶部/底部切成一条直边。统一透明，让背景铺到系统栏下面，
        // 只靠 isAppearanceLight* 控制图标明暗（暗底配白图标，亮底配深图标）。
        @Suppress("DEPRECATION")
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        @Suppress("DEPRECATION")
        window.navigationBarColor = android.graphics.Color.TRANSPARENT
        val controller = WindowCompat.getInsetsController(window, view)
        controller.isAppearanceLightStatusBars = !dark
        controller.isAppearanceLightNavigationBars = !dark
    }

    BackHandler { onBack() }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.badge_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Image(
            painter = painterResource(R.drawable.badge_bg_dark),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { alpha = darkAlpha }
        )
        // 亮色垫一层极淡白纱，让暗色金属压得住；
        // 暗色只加一点深色，别把落日那圈暖光糊掉
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(if (dark) Color(0x14000000) else Color(0x12FFFFFF))
        )

        // 背景图铺满整屏（含状态栏/手势条），内容自己避开系统栏。
        // 这一页现在画在 safeDrawing 之外，就是为了让 badge_bg 不上下露出底色。
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, top = 8.dp, end = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "← " + stringResource(R.string.common_back),
                    color = ink2,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier
                        .clip(squircle(999.dp))
                        .clickable { onBack() }
                        .padding(horizontal = 8.dp, vertical = 10.dp)
                )
                Spacer(Modifier.weight(1f))
                // 背景明暗开关：只作用于这一页，不动 App 主题
                SoftTag(
                    text = stringResource(
                        if (dark) R.string.badge_stage_bg_dark else R.string.badge_stage_bg_light
                    ),
                    foreground = if (dark) Color(0xFFE7EDF3) else Color(0xFF4A5560),
                    background = if (dark) Color(0x1FFFFFFF) else Color(0x1A142028),
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .clickable {
                            val next = if (dark) "light" else "dark"
                            bgMode = next
                            store.badgeStageBg = next
                        }
                )
                SoftTag(
                    text = stringResource(
                        if (modelPath != null) R.string.badge_stage_real3d else R.string.badge_stage_image3d
                    ),
                    // 暗底是默认，标签必须跟着翻色：深绿字压深底几乎看不见
                    foreground = when {
                        modelPath != null && dark -> Color(0xFF9BE7C4)
                        modelPath != null -> Color(0xFF17603F)
                        dark -> Color(0xFFC2CBD5)
                        else -> Color(0xFF4A5560)
                    },
                    background = if (modelPath != null) Color(0x331D9E75) else Color(0x24142028)
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                if (modelPath != null) {
                    // 与解锁弹窗一致，首帧到达前用同一枚徽章的透明缩略图。
                    var ready by remember(modelPath) { mutableStateOf(false) }
                    Badge3DView(
                        modelPath = modelPath,
                        modifier = Modifier.fillMaxSize(),
                        onStats = { stats = it },
                        onReady = { ready = true }
                    )
                    val poster = badgeRes(achievementId)
                    if (!ready && poster != null) {
                        val fit = POSE_OVERRIDE[achievementId]?.fitScale ?: 1f
                        Image(
                            painter = painterResource(poster),
                            contentDescription = null,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxSize(0.92f / fit)
                        )
                    }
                } else {
                    val res = badgeRes(achievementId)
                    if (res != null) {
                        FakeBadge3D(
                            res = res,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 36.dp, vertical = 24.dp)
                        )
                    } else {
                        Text(
                            text = stringResource(R.string.badge_stage_no_asset),
                            color = ink2,
                            fontSize = 13.sp
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(start = 24.dp, end = 24.dp, bottom = 26.dp)
            ) {
                Text(
                    text = ach?.let { achievementTitle(it.id, it.title) } ?: achievementId,
                    color = ink,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(6.dp))
                if (ach != null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(rarityColors(ach.rarity).face)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(rarityName(ach.rarity), color = ink2, fontSize = 12.sp)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = achCondition(ach.id, ach.conditionText),
                        color = ink2,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                }
                if (modelPath != null) {
                    // 放大/平移是这一版才加的手势，用户未必会自己试出来，写一行提示
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.badge_stage_gesture_hint),
                        color = ink2,
                        fontSize = 10.sp
                    )
                }
                if (modelPath != null && stats.isNotEmpty() && devMode) {
                    Spacer(Modifier.height(8.dp))
                    Text(stats, color = ink2, fontSize = 10.sp)
                }
            }
        }
    }
}
