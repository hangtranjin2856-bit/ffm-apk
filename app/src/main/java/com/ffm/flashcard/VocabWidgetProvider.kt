package com.ffm.flashcard

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import kotlin.random.Random

data class VocabItem(
    val langLabel: String,
    val word: String,
    val phonetic: String,
    val meaning: String
)

class VocabWidgetProvider : AppWidgetProvider() {

    companion object {
        const val ACTION_NEXT_WORD = "com.ffm.flashcard.ACTION_NEXT_WORD"

        private val VOCAB_LIST = listOf(
            VocabItem("EN • N1", "introduce", "/ˌɪn.trəˈdjuːs/", "giới thiệu • 介绍 • 소개하다"),
            VocabItem("ZH • N1", "你好", "nǐ hǎo", "hello • 안녕하세요"),
            VocabItem("KO • N1", "아이", "ai", "child • 小孩"),
            VocabItem("EN • N1", "greeting", "/ˈɡriː.tɪŋ/", "lời chào • 问候 • 인사"),
            VocabItem("EN • N1", "hometown", "/ˈhəʊm.taʊn/", "quê quán • 家乡 • 고향"),
            VocabItem("ZH • N1", "早上好", "zǎoshang hǎo", "good morning • 좋은 아침이에요"),
            VocabItem("KO • N1", "우산", "usan", "umbrella • 雨伞"),
            VocabItem("EN • N2", "occupation", "/ˌɒk.jəˈpeɪ.ʃən/", "nghề nghiệp • 职业 • 직업"),
            VocabItem("ZH • N2", "名字", "míngzi", "name • 이름"),
            VocabItem("KO • N2", "오이", "oi", "cucumber • 黄瓜"),
            VocabItem("EN • N2", "workplace", "/ˈwɜːk.pleɪs/", "nơi làm việc • 工作地点 • 직장"),
            VocabItem("ZH • N2", "发音", "fāyīn", "pronunciation • 발음"),
            VocabItem("KO • N2", "가수", "gasu", "singer • 歌手")
        )

        fun updateWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {
            val item = VOCAB_LIST[Random.nextInt(VOCAB_LIST.size)]
            val views = RemoteViews(context.packageName, R.layout.widget_vocab)

            views.setTextViewText(R.id.widget_lang, item.langLabel)
            views.setTextViewText(R.id.widget_word, item.word)
            views.setTextViewText(R.id.widget_phonetic, item.phonetic)
            views.setTextViewText(R.id.widget_meaning, item.meaning)

            val nextIntent = Intent(context, VocabWidgetProvider::class.java).apply {
                action = ACTION_NEXT_WORD
            }
            val pendingIntent = PendingIntent.getBroadcast(
                context,
                appWidgetId,
                nextIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_root, pendingIntent)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_NEXT_WORD) {
            val manager = AppWidgetManager.getInstance(context)
            val component = ComponentName(context, VocabWidgetProvider::class.java)
            val ids = manager.getAppWidgetIds(component)
            onUpdate(context, manager, ids)
        }
    }
}
