package com.aistudio.rhileaseme.model

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector

data class LeaseSystem(
    val id: String,
    @param:StringRes val nameRes: Int,
    @param:StringRes val statusRes: Int,
    @param:StringRes val descriptionRes: Int,
    val monthlyPriceUsd: Int,
    val icon: ImageVector
)
