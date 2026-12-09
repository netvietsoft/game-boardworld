package com.nextai.technology.boardworld

import android.annotation.SuppressLint
import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.launch

/**
 * NextAI Board World Suite — Native Kotlin + Jetpack Compose Application
 * Zero-Scene-Switch Architecture • 52 Mini-Games • 100% Sanitized NextAI Brand
 */
class NextAiBoardWorldActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NextAiBoardWorldTheme {
                NextAiBoardWorldRoot()
            }
        }
    }
}

@Composable
fun NextAiBoardWorldTheme(content: @Composable () -> Unit) {
    val darkScheme = darkColorScheme(
        primary = Color(0xFF6366F1),
        secondary = Color(0xFF10B981),
        tertiary = Color(0xFFF59E0B),
        background = Color(0xFF0F172A),
        surface = Color(0xFF1E293B),
        onPrimary = Color.White,
        onBackground = Color(0xFFF8FAFC),
        onSurface = Color(0xFFF8FAFC)
    )
    MaterialTheme(colorScheme = darkScheme, content = content)
}

@Composable
fun NextAiBoardWorldRoot() {
    val scope = rememberCoroutineScope()
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("ALL") }
    var tokens by remember { mutableIntStateOf(50) }
    var sfxMuted by remember { mutableStateOf(false) }
    var activeGame by remember { mutableStateOf<NextAiBoardGame?>(null) }
    var useWebCartridge by remember { mutableStateOf(true) }

    val favoriteMap = remember {
        mutableStateMapOf<String, Boolean>().apply {
            NextAiBoardWorldCatalog.ALL_52_GAMES.forEach { put(it.id, it.initialFavorite) }
        }
    }
    val eloMap = remember {
        mutableStateMapOf<String, Int>().apply {
            NextAiBoardWorldCatalog.ALL_52_GAMES.forEach { put(it.id, it.initialElo) }
        }
    }

    val filteredGames = remember(searchQuery, selectedCategory, favoriteMap.toMap()) {
        NextAiBoardWorldCatalog.ALL_52_GAMES.filter { game ->
            val catOk = when (selectedCategory) {
                "ALL" -> true
                "FAV" -> favoriteMap[game.id] == true
                else -> game.category == selectedCategory
            }
            val q = searchQuery.trim().lowercase()
            val queryOk = q.isEmpty() ||
                game.titleVi.lowercase().contains(q) ||
                game.titleEn.lowercase().contains(q) ||
                game.category.lowercase().contains(q) ||
                game.id.lowercase().contains(q)
            catOk && queryOk
        }
    }

    Scaffold(
        containerColor = Color(0xFF0F172A),
        topBar = {
            NextAiTopHudBar(
                tokens = tokens,
                sfxMuted = sfxMuted,
                onGrantTestTokens = {
                    tokens += 25
                    NextAiAudioSynthesizer.playHint()
                },
                onToggleMute = {
                    sfxMuted = !sfxMuted
                    NextAiAudioSynthesizer.isMuted = sfxMuted
                    if (!sfxMuted) NextAiAudioSynthesizer.playClick()
                },
                onLogoClick = { activeGame = null }
            )
        },
        bottomBar = {
            NextAiTestAdBannerFooter()
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (activeGame == null) {
                Column(modifier = Modifier.fillMaxSize()) {
                    NextAiFilterSection(
                        searchQuery = searchQuery,
                        onSearchChange = { searchQuery = it },
                        selectedCategory = selectedCategory,
                        onCategoryChange = {
                            selectedCategory = it
                            NextAiAudioSynthesizer.playClick()
                        },
                        totalShown = filteredGames.size
                    )

                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 165.dp),
                        contentPadding = PaddingValues(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(filteredGames, key = { it.id }) { game ->
                            NextAiBoardGameCard(
                                game = game,
                                isFavorite = favoriteMap[game.id] == true,
                                elo = eloMap[game.id] ?: game.initialElo,
                                onToggleFavorite = {
                                    favoriteMap[game.id] = !(favoriteMap[game.id] ?: false)
                                    NextAiAudioSynthesizer.playClick()
                                },
                                onSelectGame = {
                                    NextAiAudioSynthesizer.playMove()
                                    activeGame = game
                                }
                            )
                        }
                    }
                }
            } else {
                val currentGame = activeGame!!
                NextAiActiveGameStage(
                    game = currentGame,
                    elo = eloMap[currentGame.id] ?: currentGame.initialElo,
                    useWebCartridge = useWebCartridge,
                    onToggleWebCartridge = { useWebCartridge = !useWebCartridge },
                    onSpendTokens = { cost ->
                        if (tokens >= cost) {
                            tokens -= cost
                            NextAiAudioSynthesizer.playHint()
                            true
                        } else {
                            false
                        }
                    },
                    onMatchComplete = { outcome, difficulty ->
                        val oldElo = eloMap[currentGame.id] ?: currentGame.initialElo
                        val newElo = NextAiSecureVault.calculateNewElo(oldElo, difficulty, outcome)
                        eloMap[currentGame.id] = newElo
                        if (outcome == "WIN") {
                            tokens += 10
                            NextAiAudioSynthesizer.playWin()
                        } else {
                            NextAiAudioSynthesizer.playLose()
                        }
                        scope.launch {
                            NextAiBackendClient.postMatchTelemetry(
                                gameId = currentGame.id,
                                mode = "1P",
                                difficulty = difficulty,
                                outcome = outcome,
                                durationSec = 45
                            )
                        }
                    },
                    onExit = {
                        NextAiAudioSynthesizer.playClick()
                        activeGame = null
                    }
                )
            }
        }
    }
}

@Composable
fun NextAiTopHudBar(
    tokens: Int,
    sfxMuted: Boolean,
    onGrantTestTokens: () -> Unit,
    onToggleMute: () -> Unit,
    onLogoClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1E293B))
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { onLogoClick() }
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF6366F1), Color(0xFF10B981))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("B", color = Color.White, fontWeight = FontWeight.Black, fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    "board wolrd",
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp
                )
                Text(
                    "52 Games • Zero-Scene-Switch",
                    color = Color(0xFF94A3B8),
                    fontSize = 11.sp
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(
                color = Color(0xFF0F172A),
                shape = RoundedCornerShape(999.dp),
                modifier = Modifier
                    .border(1.dp, Color(0xFFF59E0B), RoundedCornerShape(999.dp))
                    .clickable { onGrantTestTokens() }
            ) {
                Text(
                    text = "🪙 $tokens +",
                    color = Color(0xFFFBBF24),
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Surface(
                color = Color(0xFF0F172A),
                shape = RoundedCornerShape(999.dp),
                modifier = Modifier.clickable { onToggleMute() }
            ) {
                Text(
                    text = if (sfxMuted) "🔇 Muted" else "🔊 SFX",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
fun NextAiFilterSection(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    selectedCategory: String,
    onCategoryChange: (String) -> Unit,
    totalShown: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            placeholder = { Text("Tìm 52 trò chơi ($totalShown kết quả)...", color = Color(0xFF94A3B8), fontSize = 13.sp) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val filters = listOf(
                "ALL" to "Tất Cả (52)",
                "STRATEGY" to "🧠 Chiến Thuật",
                "ACTION" to "⚡ Hành Động",
                "CLASSIC" to "🏛️ Kinh Điển",
                "CASUAL" to "🎈 Thư Giãn",
                "FAV" to "★ Yêu Thích"
            )
            filters.forEach { (cat, label) ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { onCategoryChange(cat) },
                    label = { Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                )
            }
        }
    }
}

@Composable
fun NextAiBoardGameCard(
    game: NextAiBoardGame,
    isFavorite: Boolean,
    elo: Int,
    onToggleFavorite: () -> Unit,
    onSelectGame: () -> Unit
) {
    val accent = Color(game.accentColorHex)
    val context = LocalContext.current
    val iconBitmap: ImageBitmap? = remember(game.id) {
        NextAiIconCache.getOrLoad(context, game.id)
    }
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0x22FFFFFF), RoundedCornerShape(16.dp))
            .clickable { onSelectGame() }
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(112.dp)
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF2B180A), accent.copy(alpha = 0.72f))
                        )
                    )
                    .padding(10.dp)
            ) {
                if (iconBitmap != null) {
                    Image(
                        bitmap = iconBitmap,
                        contentDescription = game.titleVi,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .size(86.dp)
                            .align(Alignment.Center)
                    )
                } else {
                    Text(
                        text = game.iconEmoji,
                        fontSize = 38.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = Color(0xCC0F172A),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = game.players,
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(Color(0xCC0F172A))
                            .clickable { onToggleFavorite() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(if (isFavorite) "★" else "☆", color = Color(0xFFFBBF24), fontSize = 13.sp)
                    }
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = game.titleVi,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = game.titleEn,
                    color = Color(0xFF94A3B8),
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = game.category,
                        color = Color(0xFF94A3B8),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "ELO $elo",
                        color = Color(0xFF34D399),
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun NextAiActiveGameStage(
    game: NextAiBoardGame,
    elo: Int,
    useWebCartridge: Boolean,
    onToggleWebCartridge: () -> Unit,
    onSpendTokens: (Int) -> Boolean,
    onMatchComplete: (String, Int) -> Unit,
    onExit: () -> Unit
) {
    var difficulty by remember { mutableIntStateOf(2) }
    val size = remember(game) { if (game.id.contains("tiktaktoe") || game.id.contains("caro")) 3 else 6 }
    val winLen = if (size == 3) 3 else 4
    var resetKey by remember { mutableIntStateOf(0) }
    var moveSeq by remember { mutableIntStateOf(0) }
    val grid = remember(game, resetKey) { Array(size) { IntArray(size) } }
    var statusBanner by remember(game, resetKey) {
        mutableStateOf("${game.titleVi}: Nhấn vào ô để thi đấu với NextAI Bot (Cấp $difficulty)!")
    }
    var gameOver by remember(game, resetKey) { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${game.iconEmoji} ${game.titleVi}",
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 17.sp
                )
                Text(
                    text = "${game.titleEn} • ELO $elo",
                    color = Color(0xFF94A3B8),
                    fontSize = 11.sp
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Button(
                    onClick = onToggleWebCartridge,
                    colors = ButtonDefaults.buttonColors(containerColor = if (useWebCartridge) Color(0xFF6366F1) else Color(0xFF334155)),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(if (useWebCartridge) "🎮 Sang Native" else "🌐 Sang HTML5", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = onExit,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF43F5E)),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("✕ Thoát", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (useWebCartridge) {
            AndroidView(
                factory = { context ->
                    WebView(context).apply {
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                        )
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.allowFileAccess = true
                        settings.allowContentAccess = true
                        settings.useWideViewPort = true
                        settings.loadWithOverviewMode = true
                        @Suppress("DEPRECATION")
                        settings.allowFileAccessFromFileURLs = true
                        @Suppress("DEPRECATION")
                        settings.allowUniversalAccessFromFileURLs = true
                        webViewClient = WebViewClient()
                        webChromeClient = WebChromeClient()
                        loadUrl("file:///android_asset/webgame/index.html?game=${game.id}")
                    }
                },
                update = { webView ->
                    val targetUrl = "file:///android_asset/webgame/index.html?game=${game.id}"
                    if (webView.url != targetUrl) {
                        webView.loadUrl(targetUrl)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
            )
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    (1..4).forEach { lvl ->
                        FilterChip(
                            selected = difficulty == lvl,
                            onClick = {
                                difficulty = lvl
                                NextAiAudioSynthesizer.playClick()
                            },
                            label = { Text("Bot L$lvl", fontSize = 12.sp, maxLines = 1) }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            if (!gameOver && onSpendTokens(5)) {
                                var placed = false
                                for (r in 0 until size) {
                                    for (c in 0 until size) {
                                        if (grid[r][c] == 0 && !placed) {
                                            grid[r][c] = 1
                                            placed = true
                                            moveSeq++
                                            statusBanner = "💡 AI Gợi ý nước đi tại ($r, $c)!"
                                            break
                                        }
                                    }
                                    if (placed) break
                                }
                            } else if (!gameOver) {
                                statusBanner = "Cần 5 Token! Nhấn 🪙 ở thanh trên để nhận token test."
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF59E0B)),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("💡 Gợi Ý (-5🪙)", color = Color(0xFF0F172A), fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                    }

                    Button(
                        onClick = {
                            NextAiAudioSynthesizer.playClick()
                            resetKey++
                            moveSeq = 0
                            gameOver = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("🔄 Ván Mới", fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                    }
                }
            }

            Surface(
                color = Color(0xFF1E293B),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Text(
                    text = statusBanner,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .border(2.dp, Color(0xFF6366F1), RoundedCornerShape(16.dp))
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(game, size, resetKey, gameOver) {
                            detectTapGestures { offset ->
                                if (gameOver) return@detectTapGestures
                                val cellW = this.size.width / size.toFloat()
                                val cellH = this.size.height / size.toFloat()
                                val r = (offset.y / cellH).toInt().coerceIn(0, size - 1)
                                val c = (offset.x / cellW).toInt().coerceIn(0, size - 1)
                                if (grid[r][c] == 0) {
                                    grid[r][c] = 1
                                    NextAiAudioSynthesizer.playMove()
                                    if (checkWin(grid, size, winLen, 1)) {
                                        gameOver = true
                                        statusBanner = "🎉 Chúc mừng! Bạn đã chiến thắng! (+10🪙, +ELO)"
                                        onMatchComplete("WIN", difficulty)
                                    } else {
                                        var botMoved = false
                                        for (br in 0 until size) {
                                            for (bc in 0 until size) {
                                                if (grid[br][bc] == 0 && !botMoved) {
                                                    grid[br][bc] = 2
                                                    botMoved = true
                                                    break
                                                }
                                            }
                                            if (botMoved) break
                                        }
                                        if (checkWin(grid, size, winLen, 2)) {
                                            gameOver = true
                                            statusBanner = "Bot đã thắng ván này! Nhấn 'Ván Mới' để phục thù."
                                            onMatchComplete("LOSS", difficulty)
                                        } else {
                                            statusBanner = "Lượt của bạn! Nhấn vào ô để tiếp tục."
                                        }
                                    }
                                    moveSeq++
                                }
                            }
                        }
                ) {
                    val _currentSeq = moveSeq
                    val cellW = this.size.width / size.toFloat()
                    val cellH = this.size.height / size.toFloat()
                    for (r in 0 until size) {
                        for (c in 0 until size) {
                            drawRect(
                                color = if ((r + c) % 2 == 0) Color(0xFF1E293B) else Color(0xFF0F172A),
                                topLeft = Offset(c * cellW, r * cellH),
                                size = Size(cellW, cellH)
                            )
                            val cellVal = grid[r][c]
                            if (cellVal == 1) {
                                val pad = cellW * 0.22f
                                drawLine(
                                    color = Color(0xFF818CF8),
                                    start = Offset(c * cellW + pad, r * cellH + pad),
                                    end = Offset((c + 1) * cellW - pad, (r + 1) * cellH - pad),
                                    strokeWidth = 10f
                                )
                                drawLine(
                                    color = Color(0xFF818CF8),
                                    start = Offset((c + 1) * cellW - pad, r * cellH + pad),
                                    end = Offset(c * cellW + pad, (r + 1) * cellH - pad),
                                    strokeWidth = 10f
                                )
                            } else if (cellVal == 2) {
                                drawCircle(
                                    color = Color(0xFF34D399),
                                    radius = cellW * 0.30f,
                                    center = Offset(c * cellW + cellW / 2f, r * cellH + cellH / 2f),
                                    style = Stroke(width = 10f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NextAiTestAdBannerFooter() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0B1120))
            .navigationBarsPadding()
            .height(38.dp)
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "GOOGLE TEST AD • ${NextAiAdTestConfig.ADMOB_TEST_BANNER_ID}",
            color = Color(0xFF34D399),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "technology.nextai.boardworld",
            color = Color(0xFF94A3B8),
            fontSize = 10.sp,
            maxLines = 1
        )
    }
}

private fun checkWin(grid: Array<IntArray>, size: Int, winLen: Int, target: Int): Boolean {
    // Check rows
    for (r in 0 until size) {
        for (c in 0..size - winLen) {
            if ((0 until winLen).all { grid[r][c + it] == target }) return true
        }
    }
    // Check cols
    for (c in 0 until size) {
        for (r in 0..size - winLen) {
            if ((0 until winLen).all { grid[r + it][c] == target }) return true
        }
    }
    // Check main diagonals
    for (r in 0..size - winLen) {
        for (c in 0..size - winLen) {
            if ((0 until winLen).all { grid[r + it][c + it] == target }) return true
        }
    }
    // Check anti diagonals
    for (r in 0..size - winLen) {
        for (c in 0..size - winLen) {
            if ((0 until winLen).all { grid[r + winLen - 1 - it][c + it] == target }) return true
        }
    }
    return false
}

private object NextAiIconCache {
    private val cache = HashMap<String, ImageBitmap?>()

    fun getOrLoad(context: android.content.Context, gameId: String): ImageBitmap? {
        if (cache.containsKey(gameId)) return cache[gameId]
        val bmp = try {
            val opts = BitmapFactory.Options().apply { inSampleSize = 2 }
            context.assets.open("webgame/assets/icons/icon_${gameId}.png").use { stream ->
                BitmapFactory.decodeStream(stream, null, opts)?.asImageBitmap()
            }
        } catch (_: Exception) {
            null
        }
        cache[gameId] = bmp
        return bmp
    }
}
