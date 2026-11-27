package com.aistudio.rhileaseme.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Anchor
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Terminal
import com.aistudio.rhileaseme.R
import com.aistudio.rhileaseme.model.LeaseSystem

class LeaseCatalogRepository {
    private val systems: List<LeaseSystem> = listOf(
        LeaseSystem(
            id = "halo",
            nameRes = R.string.system_halo_name,
            statusRes = R.string.system_halo_status,
            descriptionRes = R.string.system_halo_desc,
            monthlyPriceUsd = 12,
            icon = Icons.Outlined.Shield
        ),
        LeaseSystem(
            id = "sovereign_engine",
            nameRes = R.string.system_sovereign_name,
            statusRes = R.string.system_sovereign_status,
            descriptionRes = R.string.system_sovereign_desc,
            monthlyPriceUsd = 49,
            icon = Icons.Outlined.Layers
        ),
        LeaseSystem(
            id = "marina_calculator",
            nameRes = R.string.system_marina_name,
            statusRes = R.string.system_marina_status,
            descriptionRes = R.string.system_marina_desc,
            monthlyPriceUsd = 25,
            icon = Icons.Outlined.Anchor
        ),
        LeaseSystem(
            id = "meta_ads_dashboard",
            nameRes = R.string.system_meta_ads_name,
            statusRes = R.string.system_meta_ads_status,
            descriptionRes = R.string.system_meta_ads_desc,
            monthlyPriceUsd = 25,
            icon = Icons.Outlined.BarChart
        ),
        LeaseSystem(
            id = "code_vault",
            nameRes = R.string.system_code_vault_name,
            statusRes = R.string.system_code_vault_status,
            descriptionRes = R.string.system_code_vault_desc,
            monthlyPriceUsd = 25,
            icon = Icons.Outlined.Lock
        ),
        LeaseSystem(
            id = "payment_pipeline",
            nameRes = R.string.system_payment_pipeline_name,
            statusRes = R.string.system_payment_pipeline_status,
            descriptionRes = R.string.system_payment_pipeline_desc,
            monthlyPriceUsd = 12,
            icon = Icons.Outlined.CreditCard
        ),
        LeaseSystem(
            id = "project_shadow",
            nameRes = R.string.system_project_shadow_name,
            statusRes = R.string.system_project_shadow_status,
            descriptionRes = R.string.system_project_shadow_desc,
            monthlyPriceUsd = 12,
            icon = Icons.Outlined.Terminal
        )
    )

    fun getCatalog(): List<LeaseSystem> = systems

    fun getSystemById(id: String): LeaseSystem? = systems.find { it.id == id }
}
