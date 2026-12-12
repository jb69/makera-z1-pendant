package com.z1pendant

/**
 * What one handwheel detent feels like (Settings › Handwheel & jog › Wheel click). The vibration
 * strength slider still scales it. Every 10th detent is one step firmer.
 */
enum class WheelFeel(val label: String) {
    /** No vibration per detent (buttons, drops and limits still vibrate). */
    OFF("Off"),
    /** Faint tick (the original feel). */
    TICK("Tick"),
    /** A crisp tap: Android click primitive, iPhone rigid impact. */
    TAP("Tap"),
    /** A heavy knock: Android heavy click, iPhone heavy impact. */
    KNOCK("Knock");

    companion object {
        fun parse(s: String?): WheelFeel = entries.firstOrNull { it.name == s } ?: TICK
    }
}

/** Detent feel for the handwheel and button feedback. Android: vibrator primitives; iOS: UIKit feedback generators. */
interface Haptics {
    /** 0 = off, 1 = full. */
    var strength: Float
    /** Shown in Settings (what the hardware supports). */
    val description: String
    /** False when the phone can only vibrate at one strength: then [strength] only switches it on or off. */
    val strengthAdjustable: Boolean get() = true

    /** One detent. */
    fun tick()
    /** Every 10th detent. */
    fun majorTick()
    /**
     * One handwheel detent in the chosen [feel]; [major] = every 10th, one step firmer. Default
     * (test fakes): tick / major tick.
     */
    fun detent(feel: WheelFeel, major: Boolean) {
        if (feel == WheelFeel.OFF) return
        if (major) majorTick() else tick()
    }
    /** Clicks dropped because the machine can't keep up, or blocked (alarm, disconnected). */
    fun thud()
    /** Soft-limit reached: a double knock. */
    fun limit()
    /** Button press confirmation. */
    fun press()
}
