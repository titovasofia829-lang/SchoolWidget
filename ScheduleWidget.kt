package com.schoolwidget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.text.SimpleDateFormat
import java.util.*

class ScheduleWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (appWidgetId in appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId)
        }
    }

    companion object {
        fun updateAppWidget(context: Context, appWidgetManager: AppWidgetManager, appWidgetId: Int) {
            val views = RemoteViews(context.packageName, R.layout.widget_layout)
            val dateFormat = SimpleDateFormat("EEE, d MMM", Locale("ru"))
            views.setTextViewText(R.id.widget_date, dateFormat.format(Date()))

            // Пример данных (в реальном приложении брать из SharedPreferences / Room)
            views.setTextViewText(R.id.widget_lessons, "1. Математика 08:30\n2. Русский 09:25\n3. Физика 10:30")
            views.setTextViewText(R.id.widget_next, "До следующего: 15 мин")

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
