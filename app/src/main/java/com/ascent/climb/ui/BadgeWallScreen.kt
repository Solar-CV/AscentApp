package com.ascent.climb.ui

import com.ascent.climb.R
import androidx.compose.ui.res.stringResource
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ascent.climb.data.ACHIEVEMENTS
import com.ascent.climb.data.AchCategory
import com.ascent.climb.data.Achievement
import com.ascent.climb.data.ProgressStore

/**
 * 全部徽章墙：40 枚全量展示，**未解锁以灰度呈现**（可预览，但不是已获得状态）。
 * 隐藏成就在未解锁时不显示形象，只显示「?」占位。
 */
@Composable
fun BadgeWallScreen(
    store: ProgressStore,
    achRevision: Int,
    onBack: () -> Unit,
    onOpenBadge: (String) -> Unit = {}
) {
    val unlocked = remember(achRevision) { store.unlockedAchievements.toSet() }

    // 系统返回 / 全面屏侧滑手势：回到个人主页，而不是退出 App
    BackHandler { onBack() }

    Box(modifier = Modifier.fillMaxWidth().background(Ascent.Bg)) {
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 28.dp)
        ) {
            item(key = "head") {
                Row(
                    modifier = Modifier
                        .clip(squircle(999.dp))
                        .clickable { onBack() }
                        .padding(vertical = 8.dp, horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Ic.ChevronLeft, contentDescription = null, tint = Ascent.Fg2, modifier = Modifier.width(20.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(stringResource(R.string.common_back), color = Ascent.Fg2, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
                Spacer(Modifier.height(8.dp))
                Text(stringResource(R.string.badge_wall_title), color = Ascent.Fg, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.badge_wall_subtitle_2, unlocked.size, ACHIEVEMENTS.size),
                    color = Ascent.Fg3,
                    fontSize = 12.sp
                )
                Spacer(Modifier.height(14.dp))
            }

            AchCategory.entries.forEach { cat ->
                val group = ACHIEVEMENTS.filter { it.category == cat }
                if (group.isEmpty()) return@forEach
                item(key = "lb_$cat") {
                    MonoLabel(
                        "${achCategoryName(cat)} · ${group.count { it.id in unlocked }} / ${group.size}",
                        modifier = Modifier.padding(top = 6.dp, bottom = 8.dp)
                    )
                }
                item(key = "g_$cat") {
                    OutlineCard(gap = 12, modifier = Modifier.padding(bottom = 14.dp)) {
                        group.chunked(4).forEach { row ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                row.forEach { a ->
                                    Box(modifier = Modifier.weight(1f)) {
                                        BadgeWallItem(
                                            a = a,
                                            unlocked = a.id in unlocked,
                                            onClick = { onOpenBadge(a.id) }
                                        )
                                    }
                                }
                                repeat(4 - row.size) { Spacer(Modifier.weight(1f)) }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * 徽章墙的一格。**只有已解锁的能点**——未解锁的本身是灰度预览，点开看 3D
 * 等于提前泄露形象；隐藏成就更不该给入口。
 */
@Composable
private fun BadgeWallItem(a: Achievement, unlocked: Boolean, onClick: () -> Unit) {
    val concealed = a.hidden && !unlocked
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        // 灰度预览与已解锁项共用尺寸，解锁后只改变颜色和点击行为。
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (unlocked) Modifier.clip(squircle(14.dp)).clickable(onClick = onClick)
                else Modifier
            )
            .padding(vertical = 4.dp)
    ) {
        AchievementBadge(
            id = a.id,
            unlocked = unlocked,
            concealed = concealed,
            size = 56.dp
        )
        Spacer(Modifier.height(5.dp))
        Text(
            text = if (concealed) stringResource(R.string.badge_hidden) else achievementTitle(a.id, a.title),
            color = if (unlocked) Ascent.Fg else Ascent.Fg2,
            fontSize = 10.sp,
            lineHeight = 15.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = rarityName(a.rarity),
            color = if (unlocked) rarityTextColor(a.rarity) else Ascent.Fg2,
            fontSize = 9.sp,
            lineHeight = 13.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
