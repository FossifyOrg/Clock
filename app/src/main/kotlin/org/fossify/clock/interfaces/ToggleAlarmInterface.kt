package org.fossify.clock.interfaces

interface ToggleAlarmInterface {
    fun alarmToggled(id: Int, isEnabled: Boolean)

    fun alarmSkipped(id: Int)
}
