package com.stochastictinkr.broken.arrow.fix

import arrow.optics.optics

@optics
data class Broken(val a: Int) {
    companion object {
        val breaks = a
    }
}

@optics
data class Fixes(val a: Int) {
    companion object {
    }
}