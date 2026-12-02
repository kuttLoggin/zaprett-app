package com.cherret.zaprett.byedpi

class NativeBridge {
    companion object {
        init {
            System.loadLibrary("byedpi")
        }
    }

    external fun jniStartProxy(args: Array<String>): Int
    external fun jniStopProxy(): Int
}

internal fun normalizeByeDpiAutoTriggers(args: List<String>): List<String> {
    fun normalize(value: String): String = value.split(',').joinToString(",") { trigger ->
        // Older ByeDPI versions accepted `a` as an alias for the TLS error trigger `s`.
        if (trigger == "a") "s" else trigger
    }

    return args.mapIndexed { index, arg ->
        val previous = args.getOrNull(index - 1)
        when {
            previous == "-A" || previous == "--auto" -> normalize(arg)
            arg.startsWith("--auto=") -> "--auto=" + normalize(arg.removePrefix("--auto="))
            arg.startsWith("-A") && arg.length > 2 -> "-A" + normalize(arg.removePrefix("-A"))
            else -> arg
        }
    }
}
