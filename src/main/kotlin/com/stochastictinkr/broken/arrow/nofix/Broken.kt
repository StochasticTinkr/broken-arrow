package com.stochastictinkr.broken.arrow.nofix

import arrow.optics.optics

@optics
data class Broken(val a: Int) {
    companion object {
        val breaks = a
    }
}