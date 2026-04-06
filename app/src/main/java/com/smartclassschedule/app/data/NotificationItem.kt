package com.smartclassschedule.app.data

sealed class NotificationItem {
    data class ScheduleItem(val schedule: Schedule) : NotificationItem()
    data class TaskItem(val task: Task) : NotificationItem()
}
