package com.nox.feature.agent.data.local

import android.content.Context

/**
 * 会话抽屉里「按时间分组折叠」的状态持久化。
 *
 * 存的是折叠集合（默认空 = 全部展开），键是分组标识（`today` / `7d` / `30d` / `yyyy-MM`），
 * 不是列表下标——会话增减时下标会错位到另一组。
 *
 * 用 SharedPreferences 而不是 rememberSaveable：后者只在配置变更与系统回收进程时
 * 通过 savedInstanceState 恢复，用户主动关掉 App 再打开就丢了。
 */
class SessionGroupCollapseStore(context: Context) {

    private val prefs = context.getSharedPreferences("session_group_collapse", Context.MODE_PRIVATE)

    fun collapsedGroupKeys(): Set<String> =
        prefs.getStringSet(KEY, null)?.toSet() ?: emptySet()

    /** 传新集合副本写入：SharedPreferences 禁止复用已存实例。 */
    fun save(collapsedGroupKeys: Set<String>) {
        prefs.edit().putStringSet(KEY, HashSet(collapsedGroupKeys)).apply()
    }

    private companion object {
        const val KEY = "collapsed_group_keys"
    }
}
