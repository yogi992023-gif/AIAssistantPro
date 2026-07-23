package com.yogi.greetingsdk.model

data class RootResult(
    val isRooted: Boolean,
    val riskLevel: RiskLevel,
    val message: String
)

enum class RiskLevel {
    LOW,
    MEDIUM,
    HIGH
}